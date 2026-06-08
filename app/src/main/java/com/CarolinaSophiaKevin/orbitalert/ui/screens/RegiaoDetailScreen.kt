package com.CarolinaSophiaKevin.orbitalert.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.CarolinaSophiaKevin.orbitalert.model.Estado
import com.CarolinaSophiaKevin.orbitalert.repository.getEstadosByRegiao
import com.CarolinaSophiaKevin.orbitalert.repository.getRegiaoById
import com.CarolinaSophiaKevin.orbitalert.ui.components.EstadoCard
import com.CarolinaSophiaKevin.orbitalert.ui.components.OrbitTopBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegiaoDetailScreen(
    regiaoId: Int,
    onBackClick: () -> Unit,
    onEstadoClick: (Estado) -> Unit
) {
    val regiao = getRegiaoById(regiaoId)

    Scaffold(
        topBar = {
            OrbitTopBar(
                actions = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        if (regiao == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(text = "Região não encontrada")
            }
        } else {
            val estados = getEstadosByRegiao(regiao.category)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = regiao.title,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(text = regiao.description)

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Categoria: ${regiao.category}",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Estados monitorados",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(estados) { estado ->
                        EstadoCard(
                            estado = estado,
                            onClick = {
                                onEstadoClick(it)
                            }
                        )
                    }
                }
            }
        }
    }
}