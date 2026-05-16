package com.example.pvzwiki

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pvzwiki.content.HomeActivity
import com.example.pvzwiki.retrofit.DatabaseManager
import com.example.pvzwiki.ui.CustomTextField
import com.example.pvzwiki.ui.theme.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            PvzWikiTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(color = colorFondo)
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Spacer(modifier = Modifier.height(80.dp))

                        Text(
                            text = stringResource(R.string.login),
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(16.dp))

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
                                .fillMaxWidth(0.5f)
                                .aspectRatio(1f)
                                .scale(scale)
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        var email by remember { mutableStateOf("") }
                        CustomTextField(
                            value = email,
                            onValueChange = { newEmail -> email = newEmail },
                            label = "Usuario",
                            icon = Icons.Default.Person
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        var password by remember { mutableStateOf("") }
                        CustomTextField(
                            value = password,
                            onValueChange = { newPassword -> password = newPassword },
                            label = stringResource(R.string.password),
                            icon = Icons.Default.Lock,
                            isPassword = true
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        Button(
                            onClick = {
                                if (email.isNotBlank() && password.isNotBlank()) {
                                    CoroutineScope(Dispatchers.Main).launch {
                                        val (success, message) = DatabaseManager.loginUser(email, password)
                                        if (success) {
                                            Toast.makeText(this@LoginActivity, "Bienvenido", Toast.LENGTH_SHORT).show()
                                            startActivity(Intent(this@LoginActivity, HomeActivity::class.java))
                                            finish()
                                        } else {
                                            Toast.makeText(this@LoginActivity, message ?: "Error al iniciar sesión", Toast.LENGTH_LONG).show()
                                        }
                                    }
                                } else {
                                    Toast.makeText(this@LoginActivity, "Completa todos los campos", Toast.LENGTH_SHORT).show()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorBotonClaro,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .shadow(4.dp, shape = RoundedCornerShape(24.dp)),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.login),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = stringResource(R.string.register_invite),
                            fontSize = 16.sp,
                            color = Color.White,
                            modifier = Modifier
                                .clickable {
                                    startActivity(
                                        Intent(
                                            this@LoginActivity,
                                            RegisterActivity::class.java
                                        )
                                    )
                                }
                                .padding(8.dp)
                        )
                    }
                }
            }
        }
    }
}