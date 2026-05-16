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
import com.example.pvzwiki.ui.theme.PvzWikiTheme
import com.example.pvzwiki.ui.theme.colorFondo
import com.example.pvzwiki.ui.theme.colorTextField
import kotlinx.coroutines.launch

class HomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PvzWikiTheme {
                HomeWithDrawer()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun HomeWithDrawer() {
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        val openSheet = remember { mutableStateOf(false) }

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
                        val intent = Intent(this@HomeActivity, CharactersActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Misiones") {
                        val intent = Intent(this@HomeActivity, QuestActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Pase de batalla") {

                    }
                    DrawerOption("Mapas") {
                        val intent = Intent(this@HomeActivity, MapActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Estadisticas") {
                        val intent = Intent(this@HomeActivity, EstadisticaListActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Galeria") {
                        val intent = Intent(this@HomeActivity, GalleryActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text("PvZ Wiki", style = MaterialTheme.typography.titleLarge, color = Color.White)
                        },
                        navigationIcon = {
                            IconButton(onClick = {
                                scope.launch { drawerState.open() }
                            }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menú", tint = Color.White)
                            }
                        },
                        colors = TopAppBarDefaults.mediumTopAppBarColors(
                            containerColor = Color(0xFF0C0C0C)
                        )
                    )
                },
                containerColor = colorTextField
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(colorFondo)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            "¡Bienvenido a PvZ Wiki!",
                            style = MaterialTheme.typography.displayLarge,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = { openSheet.value = true },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38E07B))
                        ) {
                            Text("Mostrar ModalBottomSheet")
                        }
                    }

                    if (openSheet.value) {
                        ModalBottomSheet(
                            onDismissRequest = { openSheet.value = false },
                            containerColor = colorTextField
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("Este es un ModalBottomSheet", color = Color.White)
                                Spacer(modifier = Modifier.height(12.dp))
                                Button(
                                    onClick = { openSheet.value = false },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2B362F))
                                ) {
                                    Text("Cerrar", color = Color.White)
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
