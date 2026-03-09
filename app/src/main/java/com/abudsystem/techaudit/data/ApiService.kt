package com.abudsystem.techaudit.data

import com.abudsystem.techaudit.model.EquipoApiDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("equipos")
    suspend fun getEquipos(): Response<List<EquipoApiDto>>

    @POST("equipos")
    suspend fun postEquipo(@Body equipo: EquipoApiDto): Response<EquipoApiDto>
}