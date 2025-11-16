package com.utp.hackaton.data.api

import com.utp.hackaton.data.api.models.*
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ServiceApi {

    @POST("/auth/login")
    suspend fun login(
        @Body body: LoginRequest
    ): LoginResponse

    @GET("/events")
    suspend fun getEvents(): List<EventApiModel>

    @POST("/events/bulk")
    suspend fun uploadEvents(
        @Body body: List<EventApiModel>
    ): List<EventApiModel>

    @GET("/locations")
    suspend fun getLocations(): List<LocationApiModel>

    @POST("/locations/bulk")
    suspend fun uploadLocations(
        @Body body: List<LocationApiModel>
    ): List<LocationApiModel>

    @GET("/partidos")
    suspend fun getPartidos(): List<PartidoApiModel>

    @POST("/partidos/bulk")
    suspend fun uploadPartidos(
        @Body body: List<PartidoApiModel>
    ): List<PartidoApiModel>

}
