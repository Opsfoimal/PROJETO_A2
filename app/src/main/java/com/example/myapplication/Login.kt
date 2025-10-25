package com.seuapp.pacote

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun AppViewModel.LoginScreen(onLogin: () -> Unit, onCadastro: () -> Unit) {
    var user by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf(false) }
    val context = LocalContext.current

    Scaffold { padding ->
        Surface(modifier = Modifier.fillMaxSize().padding(padding)) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("Tela de Login", style = MaterialTheme.typography.headlineMedium)

                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = user, onValueChange = { user = it }, label = { Text("Usuário") })
                OutlinedTextField(value = senha, onValueChange = { senha = it }, label = { Text("Senha") })

                Spacer(Modifier.height(16.dp))
                Button(onClick = {
                    if (login(user, senha)) {
                        erro = false
                        onLogin()
                    } else {
                        erro = true
                        Toast.makeText(context, "Usuário ou senha inválidos", Toast.LENGTH_SHORT).show()
                    }
                }) { Text("Entrar") }

                Spacer(Modifier.height(8.dp))
                Button(onClick = onCadastro) { Text("Ir para Cadastro") }

                if (erro) {
                    Text("Erro: Usuário ou senha inválidos", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}
