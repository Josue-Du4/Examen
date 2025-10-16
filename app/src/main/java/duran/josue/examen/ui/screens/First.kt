package duran.josue.examen.ui.screens
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



// preview con las funciones y parametros para la primera pantalla
@Preview
@Composable
fun FirstPantalla() {
    Column (modifier = Modifier.background(Color.White)){
        Perfil( nombre = "Josue", grado = "Grado 8", iconoderecho = Icons.Default.Email,descripcionIco = "Grado")

        Text(text = "Comenzar", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.absolutePadding(20.dp))
        Capitulos(titulo = "Numeros",subtitulo = "Hola Numeros!")

        Text(text = "Cursos", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.absolutePadding(20.dp))
        Curso(titulos = "Introducción", fecha = "Inicia 30 de Octubre",
            precio = "$120",original = "$150", iconoColor= Color(0xFFA17DE8),
            IconoFig = {
                Icon(
                    imageVector = Icons.Filled.ShoppingCart, contentDescription = "Icono del curso",
                    tint = Color.White
                )
            }
        )
        Curso(titulos = "Los Colores", fecha = "Inicia 20 de Noviembre",
            precio = "$100",original = "$120", iconoColor= Color(0xFFA17DE8),
            IconoFig = {
                Icon(
                    imageVector = Icons.Filled.Star,
                    contentDescription = "Icono del curso",
                    tint = Color.White
                )
            }
        )
        Spacer(Modifier.height(8.dp))
        Barra()
    }

}
// 1 primera funcion composable para el perfil
@Composable
fun Perfil(modifier: Modifier = Modifier,nombre: String,grado: String,iconoderecho: ImageVector,descripcionIco: String, centrado: Boolean = false)
{
    Card(
        modifier = modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    )
    {
        Text(text = "App Mat",modifier= Modifier.align(Alignment.CenterHorizontally))
        if (centrado) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                Icon(
                    imageVector = Icons.Default.AccountCircle, contentDescription = null,
                    modifier = Modifier.size(60.dp).align(Alignment.CenterHorizontally)
                )
                Spacer(Modifier.height(height = 8.dp))
                Text(text = nombre, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.align(
                    Alignment.CenterHorizontally))
                Text(text = grado, style = MaterialTheme.typography.bodySmall, color = Color.Gray, modifier = Modifier.align(
                    Alignment.CenterHorizontally))
                Spacer(Modifier.height(height = 8.dp))
                Row (){
                    Icon(imageVector = Icons.Default.Info,contentDescription = null)
                    Text(text = descripcionIco, style = MaterialTheme.typography.bodyMedium)
                }
            }

        }else{
        Row(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Parte izquierda: Icono y Nombre
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.AccountCircle,
                    contentDescription = null,
                    modifier = Modifier.size(28.dp)
                )
                Spacer(Modifier.width(8.dp))
                Column {
                    Text(text = nombre, style = MaterialTheme.typography.bodyMedium,)
                    Text(text = grado, style = MaterialTheme.typography.bodySmall, color = Color.Gray
                    )
                }
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Spacer(Modifier.width(12.dp))
                    Icon(imageVector = iconoderecho, contentDescription = null,)
                    Text(text = descripcionIco)
                }
            }

        }
    }
}
//2 segunda funcion composable para el card de en medio Numeros
@Composable
fun Capitulos(titulo: String, subtitulo: String) {

    Card(modifier = Modifier.fillMaxWidth().padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)){
        Column(modifier = Modifier.padding(18.dp)) {
            Spacer(Modifier.height(1.dp))
            //Spacer(Modifier.height(14.dp))
            //Row(verticalAlignment = Alignment.Bottom) {
                Text(text = titulo, style = MaterialTheme.typography.displaySmall)
            //}
            Spacer(Modifier.height(4.dp))
            Text(text = subtitulo, style = MaterialTheme.typography.bodyMedium)
            Spacer(Modifier.height(14.dp))
            Button(onClick = {}) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,contentDescription = null,
                )
                Text(text = "Start")
            }

        }
    }
}
// 3 tercera funcion composable para los cursos
@Composable
fun Curso(
    titulos: String,
    fecha: String,
    precio: String,
    original: String,
    iconoColor: Color,
    IconoFig: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconoColor),
                contentAlignment = Alignment.Center
            ) {
                IconoFig()
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = titulos,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = fecha,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = precio,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFFFAC2C)
            )
            Text(
                text = buildAnnotatedString {
                    withStyle(style = SpanStyle(textDecoration = TextDecoration.LineThrough)) {
                        append(original)
                    }
                },
                color = Color.LightGray,
                fontSize = 12.sp
            )
        }
    }
}
@Composable
fun Barra() {
    Row(
        modifier = Modifier.fillMaxWidth().background(Color(0xFFFFFFFF)).padding(12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Icon(
            imageVector = Icons.Default.ShoppingCart, contentDescription = "Carrito"
        )
        Icon(
            imageVector = Icons.Default.Person, contentDescription = "Perfil"
        )
    }
}
