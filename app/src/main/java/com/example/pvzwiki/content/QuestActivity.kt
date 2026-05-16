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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.pvzwiki.R
import com.example.pvzwiki.content.MapActivity
import com.example.pvzwiki.dao.Quest
import com.example.pvzwiki.dao.QuestDao
import com.example.pvzwiki.dao.QuestDatabase
import com.example.pvzwiki.ui.theme.*
import kotlinx.coroutines.launch
import kotlin.jvm.java

class QuestActivity : ComponentActivity() {
    private lateinit var questDao: QuestDao

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = QuestDatabase.getDatabase(this)
        questDao = database.questDao()

        enableEdgeToEdge()
        setContent {
            PvzWikiTheme {
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                var questList by remember { mutableStateOf<List<Quest>>(emptyList()) }

                LaunchedEffect(Unit) {
                    lifecycleScope.launch {
                        questDao.getAllQuests().collect { quests ->
                            questList = quests
                        }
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
                                val intent = Intent(this@QuestActivity, HomeActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Personajes") {
                                val intent = Intent(this@QuestActivity, CharactersActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Misiones") {
                                val intent = Intent(this@QuestActivity, QuestActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Pase de batalla")
                            DrawerOption("Mapas") {
                                val intent = Intent(this@QuestActivity, MapActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Estadisticas") {
                                val intent = Intent(this@QuestActivity, EstadisticaListActivity::class.java)
                                startActivity(intent)
                            }
                            DrawerOption("Galeria"){
                                val intent = Intent(this@QuestActivity, GalleryActivity::class.java)
                                startActivity(intent)
                            }
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            TopAppBar(
                                title = {
                                    Text("Desafíos", style = MaterialTheme.typography.titleLarge, color = Color.White)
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
                                    startActivity(Intent(this@QuestActivity, QuestInsertActivity::class.java))
                                },
                                containerColor = colorBotonClaro,
                                contentColor = Color.White
                            ) {
                                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar misión")
                            }
                        },
                        containerColor = colorFondo
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .padding(innerPadding)
                                .fillMaxSize()
                                .background(colorFondo)
                                .padding(horizontal = 24.dp, vertical = 16.dp),
                            verticalArrangement = Arrangement.Top,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            LazyColumn(
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                items(questList) { quest ->
                                    Card(
                                        colors = CardDefaults.cardColors(containerColor = colorTextField),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                val intent = Intent(
                                                    this@QuestActivity,
                                                    QuestUpdateActivity::class.java
                                                )
                                                intent.putExtra("questId", quest.id)
                                                intent.putExtra("questName", quest.name)
                                                intent.putExtra(
                                                    "questDescription",
                                                    quest.description
                                                )
                                                intent.putExtra(
                                                    "questRequirements",
                                                    quest.requirements
                                                )
                                                startActivity(intent)
                                            }
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(quest.name, style = MaterialTheme.typography.bodyLarge, color = Color.White)
                                            Text(quest.description, style = MaterialTheme.typography.bodyMedium, color = colorSombraText)
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text("Creado el: ${quest.createdAt}", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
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
