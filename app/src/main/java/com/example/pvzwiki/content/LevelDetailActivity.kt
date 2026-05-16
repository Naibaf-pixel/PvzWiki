package com.example.pvzwiki.content

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pvzwiki.R
import com.example.pvzwiki.content.CharactersActivity
import com.example.pvzwiki.content.MapActivity
import com.example.pvzwiki.ui.theme.PvzWikiTheme
import com.example.pvzwiki.ui.theme.colorBotonOscuro
import com.example.pvzwiki.ui.theme.colorFondo
import com.example.pvzwiki.ui.theme.colorTextField
import kotlinx.coroutines.launch

class LevelDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val nombre = intent.getStringExtra("nombre") ?: ""
        val descripcion = intent.getStringExtra("descripcion") ?: ""
        val foto = intent.getStringExtra("foto") ?: ""

        setContent {
            PvzWikiTheme {
                LevelDetailWithDrawer(nombre, descripcion, foto)
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun LevelDetailWithDrawer(nombre: String, descripcion: String, foto: String) {
        val drawerState = rememberDrawerState(DrawerValue.Closed)
        val scope = rememberCoroutineScope()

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
                        val intent = Intent(this@LevelDetailActivity, HomeActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Personajes") {
                        val intent = Intent(this@LevelDetailActivity, CharactersActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Misiones") {
                        val intent = Intent(this@LevelDetailActivity, QuestActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Pase de batalla")
                    DrawerOption("Mapas") {
                        val intent = Intent(this@LevelDetailActivity, MapActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Estadisticas") {
                        val intent = Intent(this@LevelDetailActivity, EstadisticaListActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Opciones")
                }
            }
        ) {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = {
                            Text("Detalle del Nivel", color = Color.Companion.White)
                        },
                        navigationIcon = {
                            IconButton(onClick = {
                                scope.launch { drawerState.open() }
                            }) {
                                Icon(
                                    Icons.Default.Menu,
                                    contentDescription = "Menú",
                                    tint = Color.Companion.White
                                )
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
                    modifier = Modifier.Companion
                        .padding(padding)
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.Companion.CenterHorizontally
                ) {
                    Text(
                        text = nombre,
                        fontSize = 28.sp,
                        fontWeight = MaterialTheme.typography.titleLarge.fontWeight,
                        color = Color.Companion.White
                    )
                    Spacer(modifier = Modifier.Companion.height(12.dp))
                    Text(
                        text = descripcion,
                        fontSize = 16.sp,
                        color = Color.Companion.LightGray
                    )
                    Spacer(modifier = Modifier.Companion.height(24.dp))
                    AsyncImage(
                        model = foto,
                        contentDescription = "Imagen del nivel",
                        contentScale = ContentScale.Companion.Crop,
                        modifier = Modifier.Companion
                            .fillMaxWidth()
                            .height(240.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                }
            }
        }
    }

    @Composable
    fun DrawerOption(text: String, onClick: (() -> Unit)? = null) {
        Text(
            text,
            modifier = Modifier.Companion
                .fillMaxWidth()
                .clickable { onClick?.invoke() }
                .padding(horizontal = 24.dp, vertical = 12.dp),
            style = MaterialTheme.typography.bodyLarge,
            color = Color.Companion.White
        )
    }
}