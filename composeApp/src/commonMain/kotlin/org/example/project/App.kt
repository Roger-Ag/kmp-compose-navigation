package org.example.project

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.compose.ui.tooling.preview.Preview


@OptIn(ExperimentalMaterial3Api::class) // Necessário para a TopAppBar no M3
@Preview
@Composable
fun App() {
    val navController = rememberNavController()

    MaterialTheme { // Garante que o tema Material3 envolva o app
        NavHost(navController = navController, startDestination = "list") {

            // Tela de Listagem
            composable("list") {
                val devices = listOf("iPhone 15", "Galaxy S24", "Pixel 8", "MacBook M3")

                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text("Dispositivos") })
                    }
                ) { padding ->
                    LazyColumn(modifier = Modifier.padding(padding).fillMaxSize()) {
                        items(devices) { device ->
                            ListItem(
                                headlineContent = { Text(device) }, // Mudou de 'text' para 'headlineContent'
                                modifier = Modifier.clickable {
                                    navController.navigate("details/$device")
                                }
                            )
                            HorizontalDivider() // Mudou de 'Divider' para 'HorizontalDivider'
                        }
                    }
                }
            }

            // Tela de Detalhes
            composable(
                route = "details/{deviceName}",
                arguments = listOf(navArgument("deviceName") { type = NavType.StringType })
            ) { backStackEntry ->
                val deviceName = backStackEntry.arguments?.getString("deviceName") ?: "Desconhecido"

                Scaffold(
                    topBar = {
                        TopAppBar(title = { Text("Detalhes") })
                    }
                ) { padding ->
                    Column(
                        modifier = Modifier.fillMaxSize().padding(padding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // No M3 usamos headlineMedium ou similar
                        Text(text = deviceName, style = MaterialTheme.typography.headlineMedium)
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = { navController.popBackStack() }) {
                            Text("Voltar")
                        }
                    }
                }
            }
        }
    }
}