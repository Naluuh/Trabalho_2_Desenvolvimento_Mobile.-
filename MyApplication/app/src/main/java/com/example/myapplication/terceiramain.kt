package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.clickable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class terceiramain : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ConfigScreen()
        }
    }
}

@Preview
@Composable
fun ConfigScreen() {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "CONFIGURAÇÕES",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(24.dp))

        ConfigItem(
            title = "Meus cursos",
            subtitle = "Trocar a visualização do curso",
            onClick = { /* Futuro */ }
        )

        Spacer(modifier = Modifier.height(12.dp))

        ConfigItem(
            title = "Apelido",
            subtitle = "Nome que aparece para você no aplicativo",
            onClick = { /* Futuro */ }
        )

        Spacer(modifier = Modifier.height(24.dp))

        ConfigItem(
            title = "Bloco de notas",
            subtitle = "Fazer anotações",
            onClick = {
                val intent = Intent(context, quartamain::class.java)
                context.startActivity(intent)
            }
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "Duda Versão 2.74.5",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.Start)
        )
    }
}

@Composable
fun ConfigItem(title: String, subtitle: String, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(4.dp),
        color = Color(0xFFEFEFEF)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = subtitle, fontSize = 14.sp, color = Color.Gray)
        }
    }
}
