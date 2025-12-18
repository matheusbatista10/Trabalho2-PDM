package com.example.healthimcapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InfoScreen(onBack: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Entenda os Cálculos") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            InfoCard(
                title = "IMC (Índice de Massa Corporal)",
                description = "O IMC é uma medida internacional usada para calcular se uma pessoa está no peso ideal.\n\n" +
                        "• Abaixo de 18.5: Abaixo do peso\n" +
                        "• 18.5 a 24.9: Peso normal\n" +
                        "• 25.0 a 29.9: Sobrepeso\n" +
                        "• 30.0 ou mais: Obesidade"
            )

            InfoCard(
                title = "TMB (Taxa Metabólica Basal)",
                description = "A TMB indica a quantidade de calorias que seu corpo gasta apenas para manter as funções vitais (como respirar, pensar e manter o coração batendo) em repouso absoluto.\n\n" +
                        "É calculado usando fórmulas científicas que levam em conta seu peso, altura, idade e gênero."
            )

            InfoCard(
                title = "Necessidade Calórica Diária",
                description = "É uma estimativa de quantas calorias você precisa ingerir por dia para MANTER seu peso atual.\n\n" +
                        "O app calcula isso multiplicando sua TMB por um fator médio de atividade. Se quiser emagrecer, você deve ingerir menos calorias do que este número."
            )

            InfoCard(
                title = "Peso Ideal",
                description = "Esta é uma estimativa baseada em um IMC médio de 22, considerado saudável para a maioria das pessoas.\n\n" +
                        "Serve apenas como referência geral e não substitui a avaliação de um médico ou nutricionista."
            )
        }
    }
}

@Composable
fun InfoCard(title: String, description: String) {
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
