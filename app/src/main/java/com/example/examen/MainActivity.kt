package com.example.examen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.examen.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.White) {
                    ContenedorPrincipal()
                }
            }
        }
    }
}

@Composable
fun ContenedorPrincipal() {
    var pantallaActual by remember { mutableStateOf("curso") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            Button(onClick = { pantallaActual = "curso" }) { Text("Course") }
            Button(onClick = { pantallaActual = "perfil" }) { Text("Me") }
        }
        Spacer(modifier = Modifier.height(20.dp))

        if (pantallaActual == "curso") DisenoCurso() else DisenoPerfil()
    }
}

@Composable
fun DisenoCurso() {
    Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
        Text("Onion Math", fontWeight = FontWeight.Bold, fontSize = 22.sp)

        Row(Modifier.padding(vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(45.dp).background(Color.LightGray, CircleShape))
            Column(Modifier.padding(start = 10.dp)) {
                Text("kyzamiz", fontWeight = FontWeight.Bold)
                Text("Grade 4", fontSize = 12.sp, color = Color.Gray)
            }
        }

        Text("Start", fontWeight = FontWeight.Bold, fontSize = 18.sp)

        Card(modifier = Modifier.fillMaxWidth().height(160.dp).padding(vertical = 8.dp), colors = CardDefaults.cardColors(containerColor = GreenCard), shape = RoundedCornerShape(20.dp)) {
            Row(Modifier.padding(16.dp)) {
                Column(Modifier.weight(1f)) {
                    Text("Numbers", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Hello cuddly numbers!", color = Color.White)
                    Spacer(Modifier.weight(1f))
                    Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("Start", color = GreenCard) }
                }
                Image(painter = painterResource(id = R.drawable.rana), contentDescription = null, Modifier.size(110.dp))
            }
        }

        Text("Courses", fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 10.dp))

        FilaPequena("Try for 7 Days", "Aug. 1st", "9.9", MiAzul, R.drawable.pinguino)
        FilaPequena("Autumn Term", "Sep. 1st", "398", MiMorado, R.drawable.jirafa)
    }
}

@Composable
fun DisenoPerfil() {
    Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Onion Math", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Spacer(Modifier.height(20.dp))
        Box(Modifier.size(90.dp).background(Color(0xFFFFC1C1), CircleShape))
        Text("kyzamiz", fontSize = 22.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
        Text("Grade 4", color = Color.Gray)

        Card(Modifier.fillMaxWidth().padding(top = 20.dp), colors = CardDefaults.cardColors(containerColor = GrisMuyClaro)) {
            Text("Deadline is coming!", Modifier.padding(15.dp), fontSize = 14.sp)
        }

        Text("Learning", Modifier.align(Alignment.Start).padding(top = 25.dp), fontWeight = FontWeight.Bold, fontSize = 18.sp)

        TarjetaGrande("Autumn Term", "Week 1", MiMorado, R.drawable.jirafa)
        Spacer(Modifier.height(10.dp))
        TarjetaGrande("Try for 7 Days", "Day 2", MiAzul, R.drawable.pinguino)
    }
}

@Composable
fun FilaPequena(titulo: String, sub: String, precio: String, color: Color, img: Int) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(55.dp).background(color, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Image(painter = painterResource(id = img), contentDescription = null, Modifier.size(40.dp))
        }
        Column(Modifier.padding(start = 12.dp).weight(1f)) {
            Text(titulo, fontWeight = FontWeight.Bold)
            Text(sub, fontSize = 12.sp, color = Color.Gray)
        }
        Text("$$precio", color = MiNaranja, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun TarjetaGrande(titulo: String, sub: String, color: Color, img: Int) {
    Card(Modifier.fillMaxWidth().height(130.dp), colors = CardDefaults.cardColors(containerColor = color), shape = RoundedCornerShape(15.dp)) {
        Row(Modifier.padding(15.dp)) {
            Column(Modifier.weight(1f)) {
                Text(titulo, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(sub, color = Color.White, fontSize = 13.sp)
                Spacer(Modifier.weight(1f))
                Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.White)) { Text("Start", color = color, fontSize = 12.sp) }
            }
            Image(painter = painterResource(id = img), contentDescription = null, Modifier.size(90.dp))
        }
    }
}