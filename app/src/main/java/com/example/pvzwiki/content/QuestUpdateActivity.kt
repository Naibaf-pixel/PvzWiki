package com.example.pvzwiki.content

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.lifecycleScope
import com.example.pvzwiki.dao.Quest
import com.example.pvzwiki.dao.QuestDatabase
import com.example.pvzwiki.ui.CustomTextField
import com.example.pvzwiki.ui.theme.PvzWikiTheme
import com.example.pvzwiki.ui.theme.colorBotonClaro
import com.example.pvzwiki.ui.theme.colorFondo
import kotlinx.coroutines.launch

class QuestUpdateActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val bundle = intent.extras!!
        val questId = bundle.getInt("questId")
        val questName = bundle.getString("questName").toString()
        val questDescription = bundle.getString("questDescription").toString()
        val questRequirements = bundle.getString("questRequirements").toString()

        enableEdgeToEdge()
        setContent {
            var id by remember { mutableStateOf(questId) }
            var name by remember { mutableStateOf(questName) }
            var description by remember { mutableStateOf(questDescription) }
            var requirements by remember { mutableStateOf(questRequirements) }

            PvzWikiTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .background(colorFondo)
                            .padding(32.dp),
                        verticalArrangement = Arrangement.Top,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Actualizar misión",
                            fontSize = 26.sp,
                            color = Color.White,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        CustomTextField(
                            value = id.toString(),
                            onValueChange = { id = it.toIntOrNull() ?: questId },
                            label = "Código de la misión",
                            icon = Icons.Default.Info
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        CustomTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = "Nombre de la misión",
                            icon = Icons.Default.Info
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        CustomTextField(
                            value = description,
                            onValueChange = { description = it },
                            label = "Descripción",
                            icon = Icons.Default.Description
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        CustomTextField(
                            value = requirements,
                            onValueChange = { requirements = it },
                            label = "Requisitos",
                            icon = Icons.Default.List
                        )

                        Spacer(modifier = Modifier.weight(1f))

                        Button(
                            onClick = {
                                val database = QuestDatabase.getDatabase(this@QuestUpdateActivity)
                                val questDao = database.questDao()
                                lifecycleScope.launch {
                                    val quest = Quest(id = id, name = name, description = description, requirements = requirements)
                                    questDao.updateQuestion(quest)
                                    finish()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorBotonClaro,
                                contentColor = Color.White
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .padding(top = 16.dp),
                            shape = RoundedCornerShape(24.dp)
                        ) {
                            Text("Actualizar")
                        }
                    }
                }
            }
        }
    }
}
