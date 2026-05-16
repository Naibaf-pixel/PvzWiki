package com.example.pvzwiki.retrofit

import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @FormUrlEncoded
    @POST("login.php")
    suspend fun loginUser(
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<LoginResponse>

    @FormUrlEncoded
    @POST("register.php")
    suspend fun registerUser(
        @Field("username") username: String,
        @Field("email") email: String,
        @Field("password") password: String
    ): Response<RegisterResponse>

    @GET("get_characters.php")
    suspend fun getCharacters(): Response<List<Character>>

    @GET("get_levels.php")
    suspend fun getLevels(): Response<List<Level>>
}
