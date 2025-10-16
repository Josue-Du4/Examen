package duran.josue.examen.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun secondPantalla(){
    Column (modifier = Modifier.background(Color.White)){
        Perfil(nombre = "Josue", grado = "Grado 8",
        iconoderecho = Icons.Default.Info, descripcionIco = "Pronto fecha limite", centrado = true)
        Text(text = "Aprender", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.absolutePadding(20.dp))
        Capitulos(titulo = "Estaciones",subtitulo = "Semana 1!")
        Spacer(Modifier.height(5.dp))
        Capitulos(titulo = "7 dias", subtitulo = "Dia 2!")
        Spacer(Modifier.height(10.dp))
        Barra()
    }
}