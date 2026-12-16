import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// app/build.gradle.kts (dependencies ichiga qo'shing)
dependencies {
    implementation(platform("androidx.compose:compose-bom:2025.01.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
}

class Filled(
    imageVector: ImageVector,
    contentDescription: String,
    tint: Color
) {

}
