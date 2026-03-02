import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainScreen() {
    // El contenedor principal usa Box para el fondo azul y Column para el contenido blanco
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF4C51AF)) // Color de fondo azul/morado
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 20.dp)
                .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                .background(Color.White),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. Ilustración superior
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentAlignment = Alignment.Center
            ) {
                // Reemplaza 'R.drawable.illustration' con tu recurso de imagen
                Image(
                    painter = painterResource(id = android.R.drawable.ic_menu_gallery),
                    contentDescription = "Ilustración",
                    modifier = Modifier.size(250.dp)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // 2. Títulos
            Text(
                text = "Hello",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Welcome To Little Drop, where\nyou manage you daily tasks",
                fontSize = 16.sp,
                color = Color.Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 40.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // 3. Botones (Solo diseño visual)
            // Botón Login
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .height(55.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0xFF5358B8)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Login", color = Color.White, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Botón Sign Up
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 40.dp)
                    .height(55.dp)
                    .border(1.dp, Color(0xFF5358B8), RoundedCornerShape(28.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "Sign Up", color = Color(0xFF5358B8), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(40.dp))

            // 4. Sección Social
            Text(text = "Sign up using", color = Color.Gray, fontSize = 12.sp)

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SocialIcon(color = Color(0xFF3B5998)) // Facebook
                SocialIcon(color = Color(0xFFEA4335)) // Google
                SocialIcon(color = Color(0xFF0077B5)) // LinkedIn
            }
        }
    }
}

@Composable
fun SocialIcon(color: Color) {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        // Aquí irían los iconos pequeños
    }
}