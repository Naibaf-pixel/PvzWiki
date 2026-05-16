package com.example.pvzwiki.content

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.pvzwiki.R
import com.example.pvzwiki.dao.EstadisticaDao
import com.example.pvzwiki.dao.EstadisticaDatabase
import com.example.pvzwiki.dao.EstadisticaPlanta
import com.example.pvzwiki.ui.theme.*

import kotlinx.coroutines.launch

class EstadisticaListActivity : ComponentActivity() {
    private lateinit var dao: EstadisticaDao

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        dao = EstadisticaDatabase.getDatabase(this).estadisticaDao()

        setContent {
            PvzWikiTheme {
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                var lista by remember { mutableStateOf(emptyList<EstadisticaPlanta>()) }

                // Obtener datos al inicio
                LaunchedEffect(Unit) {
                    val datos = dao.obtenerTodas()
                    lista = datos
                }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(
                            modifier = Modifier.width(250.dp),
                            drawerContainerColor = colorTextField,
                            drawerContentColor = Color.White
                        ) {
                            Spacer(Modifier.height(24.dp))

                            Image(
                                painter = painterResource(id = R.drawable.pvz_logo),
                                contentDescription = "Logo PvZ",
                                modifier = Modifier
                                    .size(150.dp)
                                    .align(Alignment.CenterHorizontally)
                            )

                            Text(
                                "PvZ Wiki",
                                modifier = Modifier
                                    .padding(16.dp)
                                    .align(Alignment.CenterHorizontally),
                                style = MaterialTheme.typography.titleLarge,
                                color = Color.White
                            )

                            DrawerOption("Inicio") {
                                startActivity(Intent(this@EstadisticaListActivity, HomeActivity::class.java))
                            }
                            DrawerOption("Personajes") {
                                startActivity(Intent(this@EstadisticaListActivity, CharactersActivity::class.java))
                            }
                            DrawerOption("Mapas") {
                                startActivity(Intent(this@EstadisticaListActivity, MapActivity::class.java))
                            }
                            DrawerOption("Misiones") {
                                startActivity(Intent(this@EstadisticaListActivity, QuestActivity::class.java))
                            }
                            DrawerOption("Estadísticas") {
                                scope.launch { drawerState.close() }
                            }
                            DrawerOption("Galeria"){
                                startActivity(Intent(this@EstadisticaListActivity, GalleryActivity::class.java))
                            }
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text("Estadísticas", style = MaterialTheme.typography.titleLarge, color = Color.White)
                                },
                                navigationIcon = {
                                    IconButton(onClick = {
                                        scope.launch { drawerState.open() }
                                    }) {
                                        Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                                    }
                                },
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = colorBotonOscuro
                                )
                            )
                        },
                        floatingActionButton = {
                            FloatingActionButton(
                                onClick = {
                                    startActivity(Intent(this@EstadisticaListActivity, EstadisticaChartActivity::class.java))
                                },
                                containerColor = colorBotonClaro,
                                contentColor = Color.White
                            ) {
                                Text("📊")
                            }
                        },
                        containerColor = colorFondo
                    ) { padding ->
                        Column(
                            modifier = Modifier
                                .padding(padding)
                                .fillMaxSize()
                                .background(colorFondo)
                                .padding(16.dp)
                        ) {
                            if (lista.isEmpty()) {
                                Text(
                                    "No hay datos registrados.",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.White
                                )
                            } else {
                                LazyColumn(
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    items(lista) { item ->
                                        Card(
                                            colors = CardDefaults.cardColors(containerColor = colorTextField),
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Column(modifier = Modifier.padding(12.dp)) {
                                                Text("🌱 ${item.planta}", color = Color.White, style = MaterialTheme.typography.titleMedium)
                                                Text("🧟 Zombies derrotados: ${item.zombisDerrotados}", color = colorSombraText)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Composable
    fun DrawerOption(text: String, onClick: (() -> Unit)? = null) {
        Text(
            text,
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick?.invoke() }
                .padding(horizontal = 24.dp, vertical = 12.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = Color.White
        )
    }
}
