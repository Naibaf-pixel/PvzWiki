package com.example.pvzwiki.content

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.pvzwiki.content.LevelDetailActivity
import com.example.pvzwiki.R
import com.example.pvzwiki.content.CharactersActivity
import com.example.pvzwiki.content.QuestActivity
import com.example.pvzwiki.retrofit.DatabaseManager
import com.example.pvzwiki.retrofit.Level
import com.example.pvzwiki.ui.theme.*
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*
import kotlinx.coroutines.launch

class MapActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            PvzWikiTheme {
                MapWithDrawer()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MapWithDrawer() {
        val selectedLevelId = remember { mutableStateOf<Int?>(null) }
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        var levels by remember { mutableStateOf<List<Level>>(emptyList()) }
        val cameraPositionState = rememberCameraPositionState()

        // Cargar niveles desde la base de datos
        LaunchedEffect(true) {
            val result = DatabaseManager.getLevels()
            if (!result.isNullOrEmpty()) {
                levels = result
                cameraPositionState.position = CameraPosition.fromLatLngZoom(
                    LatLng(levels[0].latitud, levels[0].longitud), 5f
                )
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

                    DrawerOption("Inicio") {
                        val intent = Intent(this@MapActivity, HomeActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Personajes") {
                        val intent = Intent(this@MapActivity, CharactersActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Misiones") {
                        val intent = Intent(this@MapActivity, QuestActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Pase de batalla")
                    DrawerOption("Mapas") {
                        val intent = Intent(this@MapActivity, MapActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Estadisticas") {
                        val intent = Intent(this@MapActivity, EstadisticaListActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Galeria"){
                        val intent = Intent(this@MapActivity, GalleryActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Mapa de niveles", color = Color.White) },
                        navigationIcon = {
                            IconButton(onClick = {
                                scope.launch { drawerState.open() }
                            }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                            }
                        },
                        colors = TopAppBarDefaults.topAppBarColors(containerColor = colorBotonOscuro)
                    )
                },
                containerColor = colorFondo
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                ) {
                    GoogleMap(
                        modifier = Modifier.fillMaxSize(),
                        cameraPositionState = cameraPositionState
                    ) {
                        levels.forEach { level ->
                            val position = LatLng(level.latitud, level.longitud)

                            Marker(
                                state = MarkerState(position = position),
                                title = level.nombre,
                                onClick = {
                                    if (selectedLevelId.value == level.id) {
                                        // Segundo clic: abrir actividad
                                        val intent = Intent(this@MapActivity, LevelDetailActivity::class.java).apply {
                                            putExtra("nombre", level.nombre)
                                            putExtra("descripcion", level.descripcion)
                                            putExtra("foto", level.foto)
                                        }
                                        startActivity(intent)
                                        selectedLevelId.value = null
                                    } else {
                                        // Primer clic: solo mostrar el nombre
                                        selectedLevelId.value = level.id
                                    }
                                    true // Consumimos el clic
                                }
                            )



                            Circle(
                                center = position,
                                radius = 100.0,
                                fillColor = Color(0x8032CD32),
                                strokeColor = Color.Green
                            )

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
