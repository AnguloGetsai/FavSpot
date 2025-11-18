package com.getsai.favspot.data.repository

import com.getsai.favspot.data.model.LugarFavorito
import com.getsai.favspot.data.network.ApiService
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response

class LugarFavoritoRepository(private val apiService: ApiService) {

    // llama al metodo get para obtener todos los lugarse
    suspend fun getAllPlaces(): Result<List<LugarFavorito>> {
        return try {
            val response = apiService.getAllPlaces()
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                //para error de respuesta
                Result.failure(Exception("Error al obtener lugares: ${response.code()}"))
            }
        } catch (e: Exception) {
            // para error de conexion
            Result.failure(e)
        }
    }

    // llama la funcion post para crear un nuevo lugar(Multipart)
    suspend fun createPlace(
        name: RequestBody,
        latitude: RequestBody,
        longitude: RequestBody,
        notes: RequestBody?,
        icon: RequestBody?,
        image: MultipartBody.Part?
    ): Result<LugarFavorito> {
        return try {
            val response = apiService.createPlace(name, latitude, longitude, notes, icon, image)
            if (response.isSuccessful && response.body() != null) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("Error al crear lugar: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // en esta parte se agregaran mas funciones para el delete y update de lo demas
}