package com.example.pvzwiki.content

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable // Importación necesaria para DrawerOption
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons // Importación necesaria para Icons.Default.Menu
import androidx.compose.material.icons.filled.Menu // Importación necesaria para Icons.Default.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.cloudinary.android.MediaManager
import com.cloudinary.android.callback.ErrorInfo
import com.cloudinary.android.callback.UploadCallback
import com.example.pvzwiki.R
import com.example.pvzwiki.ui.theme.PvzWikiTheme
import com.example.pvzwiki.ui.theme.colorTextField
import com.example.pvzwiki.ui.theme.colorFondo // Asumo que querrás usar este color de fondo también
import kotlinx.coroutines.launch

class GalleryActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PvzWikiTheme {
                // Ahora GalleryWithDrawer contendrá el NavigationDrawer y el contenido de Gallery
                GalleryWithDrawer()
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun GalleryWithDrawer() {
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

                    // Opciones del menú del Drawer, adaptadas de HomeActivity
                    DrawerOption("Inicio") {
                        scope.launch { drawerState.close() }
                        val intent = Intent(this@GalleryActivity, HomeActivity::class.java)
                        startActivity(intent)
                        finish() // Finaliza esta actividad si quieres ir a Inicio sin volver aquí
                    }
                    DrawerOption("Personajes") {
                        scope.launch { drawerState.close() }
                        val intent = Intent(this@GalleryActivity, CharactersActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Misiones") {
                        scope.launch { drawerState.close() }
                        val intent = Intent(this@GalleryActivity, QuestActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Pase de batalla") {
                        scope.launch { drawerState.close() }
                        // Implementa la navegación para Pase de Batalla si es necesario
                    }
                    DrawerOption("Mapas") {
                        scope.launch { drawerState.close() }
                        val intent = Intent(this@GalleryActivity, MapActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Estadisticas") {
                        scope.launch { drawerState.close() }
                        val intent = Intent(this@GalleryActivity, EstadisticaListActivity::class.java)
                        startActivity(intent)
                    }
                    DrawerOption("Galeria") {
                        scope.launch { drawerState.close() }
                        // Si ya estamos en Galería, simplemente cierra el drawer y no hacemos nada más
                    }
                }
            },
            content = {
                // Aquí va el contenido de tu GalleryScreen, ahora envuelto en un Scaffold con TopAppBar
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = {
                                Text("PvZ Wiki - Galería", style = MaterialTheme.typography.titleLarge, color = Color.White)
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
                    containerColor = colorTextField // Fondo del Scaffold
                ) { innerPadding ->
                    // El contenido original de GalleryScreen, con el padding del Scaffold
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding) // Aplica el padding del Scaffold
                            .background(colorFondo) // Color de fondo para el contenido principal
                            .padding(16.dp), // Padding adicional para el contenido
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        GalleryScreenContent() // Extraemos el contenido principal de la galería a un Composable separado
                    }
                }
            }
        )
    }

    // Composable para las opciones del Drawer, copiado de HomeActivity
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

    // Hemos extraído el contenido original de GalleryScreen a esta nueva función para mantenerlo organizado
    @Composable
    fun GalleryScreenContent() {
        var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
        var isUploading by remember { mutableStateOf(false) }

        val pickImageLauncher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
            }
        }

        selectedImageUri?.let {
            Image(
                painter = rememberAsyncImagePainter(it),
                contentDescription = "Imagen seleccionada",
                modifier = Modifier
                    .size(200.dp)
                    .padding(bottom = 16.dp)
            )
        }

        Button(
            onClick = { pickImageLauncher.launch("image/*") },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38E07B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Seleccionar imagen", color = Color.Black)
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                selectedImageUri?.let { uri ->
                    isUploading = true
                    MediaManager.get().upload(uri)
                        .option("folder", "pvzwiki_gallery")
                        .callback(object : UploadCallback {
                            override fun onStart(requestId: String?) {}
                            override fun onProgress(requestId: String?, bytes: Long, totalBytes: Long) {}
                            override fun onSuccess(requestId: String?, resultData: MutableMap<Any?, Any?>?) {
                                isUploading = false
                                val url = resultData?.get("secure_url").toString()
                                Toast.makeText(this@GalleryActivity, "Subido: $url", Toast.LENGTH_LONG).show()
                            }
                            override fun onError(requestId: String?, error: ErrorInfo?) {
                                isUploading = false
                                Toast.makeText(this@GalleryActivity, "Error: ${error?.description}", Toast.LENGTH_SHORT).show()
                            }
                            override fun onReschedule(requestId: String?, error: ErrorInfo?) {}
                        })
                        .dispatch()
                } ?: Toast.makeText(this@GalleryActivity, "Selecciona una imagen", Toast.LENGTH_SHORT).show()
            },
            enabled = !isUploading,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38E07B)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (isUploading) "Subiendo..." else "Subir a Cloudinary", color = Color.Black)
        }
    }
}