package com.example.pvzwiki

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pvzwiki.ui.theme.PvzWikiTheme

import androidx.compose.ui.draw.scale
import com.example.pvzwiki.ui.theme.colorBotonClaro
import com.example.pvzwiki.ui.theme.colorBotonOscuro
import com.example.pvzwiki.ui.theme.colorFondo
import com.example.pvzwiki.ui.theme.colorSombraText
import com.example.pvzwiki.ui.theme.colorTextField

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PvzWikiTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = colorFondo)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Animación para el logo
                            var targetScale by remember { mutableStateOf(0.5f) }
                            val scale by animateFloatAsState(
                                targetValue = targetScale,
                                animationSpec = tween(1000)
                            )
                            LaunchedEffect(Unit) {
                                targetScale = 1f
                            }
                            Image(
                                painter = painterResource(id = R.drawable.pvz_logo),
                                contentDescription = "Logo de Plants vs. Zombies Wiki",
                                modifier = Modifier
                                    .fillMaxWidth(0.7f)
                                    .aspectRatio(1f)
                                    .scale(scale)
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Título y subtítulo
                            Text(
                                text = stringResource(R.string.welcome),
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = stringResource(R.string.welcome2),
                                fontSize = 16.sp,
                                color = Color.White, // Cambiado para mejor contraste
                                modifier = Modifier.padding(top = 8.dp)
                            )

                            Spacer(modifier = Modifier.height(32.dp))

                            // Botón "Iniciar Sesión"
                            Button(
                                onClick = {
                                    startActivity(Intent(this@MainActivity, LoginActivity::class.java))
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colorBotonClaro,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth(0.6f)
                                    .height(48.dp)
                                    .shadow(4.dp, shape = MaterialTheme.shapes.medium, clip = false),
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = stringResource(R.string.login),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }

                            Spacer(modifier = Modifier.height(16.dp))

                            // Botón "Registrarse"
                            Button(
                                onClick = {
                                    startActivity(Intent(this@MainActivity, RegisterActivity::class.java))
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = colorBotonClaro,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier
                                    .fillMaxWidth(0.6f)
                                    .height(48.dp)
                                    .shadow(4.dp, shape = MaterialTheme.shapes.medium, clip = false),
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Text(
                                    text = stringResource(R.string.register),
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}