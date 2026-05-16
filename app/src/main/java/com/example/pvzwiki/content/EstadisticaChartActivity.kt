package com.example.pvzwiki.content

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.pvzwiki.R
import com.example.pvzwiki.content.HomeActivity
import com.example.pvzwiki.dao.EstadisticaDao
import com.example.pvzwiki.dao.EstadisticaDatabase
import com.example.pvzwiki.dao.EstadisticaPlanta
import com.example.pvzwiki.ui.theme.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class EstadisticaChartActivity : ComponentActivity() {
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
                var datos by remember { mutableStateOf(emptyList<EstadisticaPlanta>()) }

                LaunchedEffect(Unit) {
                    datos = withContext(Dispatchers.IO) {
                        dao.obtenerTodas()
                    }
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

                            DrawerOption("Inicio") { finish() }
                            DrawerOption("Personajes") {
                                val intent = Intent(
                                    this@EstadisticaChartActivity,
                                    CharactersActivity::class.java
                                )
                                startActivity(intent)
                            }
                            DrawerOption("Misiones") {
                                val intent =
                                    Intent(this@EstadisticaChartActivity, QuestActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Pase de batalla")
                            DrawerOption("Mapas") {
                                val intent =
                                    Intent(this@EstadisticaChartActivity, MapActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Estadisticas") {
                                val intent = Intent(
                                    this@EstadisticaChartActivity,
                                    EstadisticaListActivity::class.java
                                )
                                startActivity(intent)
                            }
                            DrawerOption("Galeria") {
                                val intent =
                                    Intent(this@EstadisticaChartActivity, GalleryActivity::class.java)
                                startActivity(intent)
                            }
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text("Gráfica de Estadísticas", color = Color.White)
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
                        containerColor = colorFondo
                    ) { padding ->
                        Column(
                            modifier = Modifier
                                .padding(padding)
                                .fillMaxSize()
                                .background(colorFondo)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.Top
                        ) {
                            Text("🌱 Zombies Derrotados por Planta", style = MaterialTheme.typography.titleLarge, color = Color.White)
                            Spacer(Modifier.height(24.dp))

                            if (datos.isNotEmpty()) {
                                BarChartHorizontal(datos)
                            } else {
                                Text("No hay datos disponibles.", color = Color.White)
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

@Composable
fun BarChartHorizontal(data: List<EstadisticaPlanta>) {
    val maxZombies = data.maxOfOrNull { it.zombisDerrotados } ?: 1

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        data.forEach { item ->
            Column {
                Text(
                    text = "${item.planta} (${item.zombisDerrotados})",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White
                )
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                ) {
                    val barWidth = size.width * (item.zombisDerrotados / maxZombies.toFloat())
                    drawRect(
                        color = Color(0xFF38E07B), // verde claro personalizado
                        topLeft = Offset.Zero,
                        size = androidx.compose.ui.geometry.Size(barWidth, size.height)
                    )
                }
            }
        }
    }
}
