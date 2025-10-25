package com.seuapp.pacote.ui.screen_feature

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.flow.StateFlow
import androidx.compose.runtime.collectAsState

@Composable
fun MyScreen(vm: MyViewModel = viewModel()) {
    val itemsState = vm.items.collectAsState()
    val textState = remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        OutlinedTextField(
            value = textState.value,
            onValueChange = { textState.value = it },
            label = { Text("Nome") },
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Button(onClick = {
            if (textState.value.isNotBlank()) {
                vm.add(textState.value.trim())
                textState.value = ""
            }
        }) {
            Text("Adicionar")
        }

        LazyColumn(modifier = Modifier.padding(top = 16.dp)) {
            items(itemsState.value) { item ->
                Text(text = "${'$'}{item.id}: ${'$'}{item.name}", modifier = Modifier.padding(4.dp))
            }
        }
    }
}
