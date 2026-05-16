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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter
import com.example.pvzwiki.R
import com.example.pvzwiki.content.HomeActivity
import com.example.pvzwiki.content.MapActivity
import com.example.pvzwiki.content.QuestActivity
import com.example.pvzwiki.retrofit.Character
import com.example.pvzwiki.retrofit.DatabaseManager
import com.example.pvzwiki.ui.theme.PvzWikiTheme
import com.example.pvzwiki.ui.theme.colorBotonOscuro
import com.example.pvzwiki.ui.theme.colorFondo
import com.example.pvzwiki.ui.theme.colorTextField
import kotlinx.coroutines.launch
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetDefaults
import androidx.compose.ui.text.style.TextAlign

class CharactersActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PvzWikiTheme {
                CharactersWithDrawer()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun CharactersWithDrawer() {
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()
        val characters by produceState<List<Character>?>(initialValue = null) {
            value = DatabaseManager.getCharacters()
        }

        var selectedCharacter by remember { mutableStateOf<Character?>(null) }
        var showModal by remember { mutableStateOf(false) }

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
                        val intent = Intent(this@CharactersActivity, CharactersActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Misiones") {
                        val intent = Intent(this@CharactersActivity, QuestActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Pase de batalla") {

                    }
                    DrawerOption("Mapas") {
                        val intent = Intent(this@CharactersActivity, MapActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Estadisticas") {
                        val intent = Intent(this@CharactersActivity, EstadisticaListActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Galeria") {
                        val intent = Intent(this@CharactersActivity, GalleryActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text("Personajes", style = MaterialTheme.typography.titleLarge, color = Color.White)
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
                containerColor = Color(0xFF1A1A1A)
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize()
                        .background(Color(0xFF1A1A1A))
                ) {
                    characters?.let { list ->
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(list) { character ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selectedCharacter = character
                                            showModal = true
                                        },
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF2A2A2A))
                                ) {
                                    Column(
                                        modifier = Modifier.padding(8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Image(
                                            painter = rememberAsyncImagePainter(character.imagen_url),
                                            contentDescription = character.nombre,
                                            modifier = Modifier
                                                .height(100.dp)
                                                .fillMaxWidth()
                                        )
                                        Text(
                                            character.nombre,
                                            color = Color.White,
                                            style = MaterialTheme.typography.bodyLarge
                                        )
                                        Text(
                                            character.tipo,
                                            color = Color.LightGray,
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }
                                }
                            }
                        }
                    } ?: run {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(colorFondo),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(color = Color.White)
                        }
                    }
                }

                // MODAL BOTTOM SHEET
                if (showModal && selectedCharacter != null) {
                    ModalBottomSheet(
                        onDismissRequest = {
                            showModal = false
                            selectedCharacter = null
                        },
                        containerColor = Color(0xFF2B2B2B),
                        contentColor = Color.White,
                        tonalElevation = 8.dp,
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(selectedCharacter!!.imagen_url),
                                contentDescription = selectedCharacter!!.nombre,
                                modifier = Modifier
                                    .size(150.dp)
                                    .padding(bottom = 16.dp)
                            )
                            Text(
                                text = selectedCharacter!!.nombre,
                                style = MaterialTheme.typography.titleLarge,
                                fontSize = 22.sp,
                                color = Color.White
                            )
                            Text(
                                text = selectedCharacter!!.tipo,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.LightGray
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = selectedCharacter!!.descripcion,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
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