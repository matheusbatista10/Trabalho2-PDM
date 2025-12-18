package com.example.healthimcapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.healthimcapp.viewmodel.HealthViewModel

@Composable
fun HomeScreen(
    viewModel: HealthViewModel,
    onGoHistorico: () -> Unit,
    onGoInfo: () -> Unit
) {
    var peso by remember { mutableStateOf("") }
    var altura by remember { mutableStateOf("") }
    var idade by remember { mutableStateOf("") }
    var isMale by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val imc by viewModel.imcResult.collectAsState()
    val classificacao by viewModel.imcClassification.collectAsState()
    val tmb by viewModel.tmbResult.collectAsState()
    val idealWeight by viewModel.idealWeightResult.collectAsState()
    val dailyCalories by viewModel.dailyCaloriesResult.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Calculadora de Saúde",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onGoInfo) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Informações",
                    tint = MaterialTheme.colorScheme.primary
                )
            }
        }

        OutlinedTextField(
            value = peso,
            onValueChange = { peso = it },
            label = { Text("Peso (kg)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = altura,
            onValueChange = { altura = it },
            label = { Text("Altura (m) ex: 1.75") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = idade,
            onValueChange = { idade = it },
            label = { Text("Idade (anos)") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Text("Gênero: ", style = MaterialTheme.typography.bodyLarge)
            RadioButton(selected = isMale, onClick = { isMale = true })
            Text("Homem")
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(selected = !isMale, onClick = { isMale = false })
            Text("Mulher")
        }

        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        Button(
            onClick = {
                val pesoDouble = peso.toDoubleOrNull()
                val alturaDouble = altura.toDoubleOrNull()
                val idadeInt = idade.toIntOrNull()

                if (pesoDouble == null || alturaDouble == null || idadeInt == null ||
                    pesoDouble <= 0 || alturaDouble <= 0 || idadeInt <= 0
                ) {
                    errorMessage = "Preencha todos os campos corretamente"
                    return@Button
                }

                errorMessage = null
                viewModel.calculateAll(pesoDouble, alturaDouble, idadeInt, isMale)
                viewModel.saveMeasurement(pesoDouble, alturaDouble, idadeInt, isMale)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular e Salvar")
        }

        imc?.let { resultImc ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Resultados",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    
                    val color = when {
                        resultImc < 18.5 -> Color(0xFFEDB200) // Amarelo
                        resultImc < 25.0 -> Color(0xFF00C853) // Verde
                        resultImc < 30.0 -> Color(0xFFEDB200) // Amarelo
                        else -> Color(0xFFD50000) // Vermelho
                    }

                    Text(
                        text = "IMC: ${"%.2f".format(resultImc)}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = color
                    )
                    Text(
                        text = "Classificação: $classificacao",
                        style = MaterialTheme.typography.bodyLarge,
                        color = color
                    )

                    HorizontalDivider()

                    Text("Peso Ideal: ${"%.1f".format(idealWeight)} kg")
                    Text("TMB (Basal): ${"%.0f".format(tmb)} kcal")
                    Text("Necessidade Diária (aprox.): ${"%.0f".format(dailyCalories)} kcal")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = onGoHistorico,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver Histórico Completo")
        }
    }
}
