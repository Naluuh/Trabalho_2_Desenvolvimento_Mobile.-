package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.myapplication.MeuCursoScreen
import com.example.myapplication.terceiramain

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "tela_inicial") {
        composable("tela_inicial") { TelaInicial(navController) }
        composable("meu_curso") { MeuCursoScreen(navController) }
    }
}

@Composable
fun TelaInicial(navController: NavHostController) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Topo(context)
        Saudacao()
        BotaoResponderChamada()
        CartaoCurso()
        BotoesSecao()
        CentralAjuda()
        Spacer(modifier = Modifier.weight(1f))
        MenuInferior(navController)
    }
}

@Composable
fun Topo(context: android.content.Context) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = "Usuário",
            modifier = Modifier
                .size(40.dp)
                .background(Color.LightGray, CircleShape)
                .padding(4.dp),
            tint = Color.DarkGray
        )

        Icon(
            imageVector = Icons.Default.Settings,
            contentDescription = "Configurações",
            modifier = Modifier
                .size(28.dp)
                .background(Color(0xFFEAEAEA), CircleShape)
                .padding(4.dp)
                .clickable {
                    val intent = Intent(context, terceiramain::class.java)
                    context.startActivity(intent)
                },
            tint = Color.Gray
        )
    }
}

@Composable
fun Saudacao() {
    Text(
        text = "Olá, Nalu :)",
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 16.dp)
    )
}

@Composable
fun BotaoResponderChamada() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFEAF2FF))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = null,
                tint = Color(0xFF103D79)
            )
            Spacer(Modifier.width(8.dp))
            Text("Responder chamada", fontWeight = FontWeight.Medium)
            Spacer(Modifier.weight(1f))
            Icon(imageVector = Icons.Default.KeyboardArrowRight, contentDescription = null)
        }
    }
}

@Composable
fun CartaoCurso() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF103D79))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Superior de Tecnologia em\nAnálise e Desenvolvimento de Sistemas",
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "RGM 37481096",
                color = Color.White,
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = "CURSANDO",
                color = Color.White,
                fontSize = 12.sp,
                modifier = Modifier
                    .padding(top = 8.dp)
                    .background(Color(0xFFBBDEFB), shape = RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
fun BotoesSecao() {
    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF103D79))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Acessar aulas online", color = Color.White, fontSize = 12.sp)
                    Text("Ambiente virtual", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF90CAF9))
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Horários de aulas", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text("Disciplinas, sala e professor", color = Color.White, fontSize = 12.sp)
                }
                Spacer(Modifier.weight(1f))
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.White)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CentralAjuda() {
    var textoBusca by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        Text(
            text = "CENTRAL DE AJUDA",
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            color = Color.DarkGray
        )

        OutlinedTextField(
            value = textoBusca,
            onValueChange = { textoBusca = it },
            placeholder = { Text("Procurar no app") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp),
            singleLine = true,
            leadingIcon = {
                Icon(imageVector = Icons.Default.Search, contentDescription = "Buscar")
            }
        )
    }
}

@Composable
fun MenuInferior(navController: NavHostController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Home, contentDescription = "Início", tint = Color(0xFF103D79))
            Text("Início", fontSize = 12.sp)
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.clickable {
                navController.navigate("meu_curso")
            }
        ) {
            Icon(Icons.Default.Search, contentDescription = "Meu Curso", tint = Color.Gray)
            Text("Meu Curso", fontSize = 12.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Menu, contentDescription = "Financeiro", tint = Color.Gray)
            Text("Financeiro", fontSize = 12.sp)
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Person, contentDescription = "Perfil", tint = Color.Gray)
            Text("Perfil", fontSize = 12.sp)
        }
    }
}
