import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MeningKutubxonamEkrani()
            }
        }
    }
}

// 2-qadam: Ma'lumotlar modeli
data class Kitob(
    val id: Int,
    val nomi: String,
    val muallif: String,
    val muqovaRangi: Color,
    val sevimli: Boolean = false
)

// 1-qadam va 3-qadam: Asosiy ekran
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeningKutubxonamEkrani() {
    val kitoblar = remember {
        mutableStateListOf(
            Kitob(1, "1984", "Jorj Oruell", Color(0xFFD32F2F), true),
            Kitob(2, "O‘tkan kunlar", "Abdulla Qodiriy", Color(0xFF1976D2), false),
            Kitob(3, "Kichkina shahzoda", "Antuan de Sent-Ekzyuperi", Color(0xFFFBC02D), true),
            Kitob(4, "Sariq devni minib", "Xudoyberdi To‘xtaboyev", Color(0xFF388E3C), false),
            Kitob(5, "Alkimyogar", "Paulo Koelo", Color(0xFF7B1FA2), false)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Mening kutubxonam",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    val yangiId = kitoblar.size + 1
                    kitoblar.add(
                        Kitob(
                            id = yangiId,
                            nomi = "Yangi kitob #$yangiId",
                            muallif = "Noma'lum muallif",
                            muqovaRangi = Color(0xFF00796B)
                        )
                    )
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Kitob qo‘shish"
                )
            }
        }
    ) { ichkiPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(ichkiPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = kitoblar,
                key = { it.id }
            ) { kitob ->
                KitobKartochkasi(
                    kitob = kitob,
                    onSevimliBosildi = {
                        val indeks = kitoblar.indexOf(kitob)
                        if (indeks != -1) {
                            kitoblar[indeks] = kitob.copy(sevimli = !kitob.sevimli)
                        }
                    }
                )
            }
        }
    }
}

// 3-qadam va Bonus: Kartochka va Yurakcha
@Composable
fun KitobKartochkasi(
    kitob: Kitob,
    onSevimliBosildi: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Muqova (Yumaloq burchak; agar rasm qo'yilsa Image + ContentScale.Crop ishlatiladi)
            Box(
                modifier = Modifier
                    .size(width = 60.dp, height = 85.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(kitob.muqovaRangi),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = kitob.nomi.take(1),
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = kitob.nomi,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = kitob.muallif,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            IconButton(onClick = onSevimliBosildi) {
                Icon(
                    imageVector = if (kitob.sevimli) {
                        Icons.Filled.Favorite
                    } else {
                        Icons.Filled.FavoriteBorder
                    },
                    contentDescription = "Sevimli",
                    tint = if (kitob.sevimli) {
                        Color(0xFFE53935)
                    } else {
                        MaterialTheme.colorScheme.onSurfaceVariant
                    }
                )
            }
        }
    }
}

// Tungi va kunduzgi rejimni tekshirish
@Preview(name = "Kunduzgi", showBackground = true)
@Composable
fun PreviewLight() {
    MaterialTheme(colorScheme = lightColorScheme()) {
        MeningKutubxonamEkrani()
    }
}

@Preview(name = "Tungi", showBackground = true)
@Composable
fun PreviewDark() {
    MaterialTheme(colorScheme = darkColorScheme()) {
        MeningKutubxonamEkrani()
    }
}



