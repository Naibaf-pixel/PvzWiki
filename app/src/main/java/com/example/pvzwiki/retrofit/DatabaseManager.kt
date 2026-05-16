package com.example.pvzwiki.retrofit

import com.example.pvzwiki.retrofit.LoginResponse
import com.example.pvzwiki.retrofit.RegisterResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object DatabaseManager {

    private val api = RetrofitClient.apiService // <-- Asegúrate de tener esto

    suspend fun loginUser(email: String, password: String): Pair<Boolean, String?> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.loginUser(email, password) // <-- NO uses awaitResponse
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body?.success == true) {
                        Pair(true, body.message)
                    } else {
                        Pair(false, body?.message ?: "Credenciales incorrectas")
                    }
                } else {
                    Pair(false, "Error en la respuesta del servidor")
                }
            } catch (e: Exception) {
                Pair(false, "Error de red: ${e.localizedMessage}")
            }
        }
    }

    suspend fun registerUser(username: String, email: String, password: String): Pair<Boolean, String?> {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.registerUser(username, email, password)
                if (response.isSuccessful) {
                    val body = response.body()
                    Pair(body?.success == true, body?.message)
                } else {
                    Pair(false, "Error en la respuesta del servidor")
                }
            } catch (e: Exception) {
                Pair(false, "Error: ${e.message}")
            }
        }
    }
    suspend fun getCharacters(): List<Character>? {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getCharacters()
                if (response.isSuccessful) response.body()
                else null
            } catch (e: Exception) {
                null
            }
        }
    }
    suspend fun getLevels(): List<Level>? {
        return withContext(Dispatchers.IO) {
            try {
                val response = api.getLevels()
                if (response.isSuccessful) response.body() else null
            } catch (e: Exception) {
                null
            }
        }
    }


}
