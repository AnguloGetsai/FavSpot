package com.getsai.favspot.data.network


import com.getsai.favspot.data.model.LugarFavorito
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*
interface ApiService {

    // metodo get para obtener la lista de los lugares. La forma visual esta en el figma que les mande xd
    @GET("/api/places")
    suspend fun getAllPlaces(): Response<List<LugarFavorito>>

    // 2. metodo get para obtener lugares favoritos pero por un id.
    @GET("/api/places/{id}")
    suspend fun getPlaceById(@Path("id") id: Int): Response<LugarFavorito>

    // metodo post para crear (multipart para incluir archivo y datos). ejemplo el json de los datos y el binario de la imagen por eso es multipart
    @Multipart
    @POST("/api/places")
    suspend fun createPlace(
        @Part("name") name: RequestBody,// para el nombre del lugar
        @Part("latitude") latitude: RequestBody,
        @Part("longitude") longitude: RequestBody,
        @Part("notes") notes: RequestBody?, // opcoinal
        @Part("icon") icon: RequestBody?,   // tambien es opcional
        @Part image: MultipartBody.Part?    // este archivo al crear es opcional
    ): Response<LugarFavorito> // devuelve el lugar ya que se crea

    // con opcional me refiero que al crear como un lugar esos campos pueden ir vacios. eso no afectaria

    // metodo put para actualizar (multipart para actualizar archivo y datos)
    @Multipart
    @PUT("/api/places/{id}")
    suspend fun updatePlace(
        @Path("id") id: Int,
        @Part("name") name: RequestBody,
        @Part("latitude") latitude: RequestBody,
        @Part("longitude") longitude: RequestBody,
        @Part("notes") notes: RequestBody?,
        @Part("icon") icon: RequestBody?,
        @Part image: MultipartBody.Part? // Se puede enviar un nuevo archivo o omitir
    ): Response<LugarFavorito> // Devuelve el lugar actualizado

    // metodo delete para eliminar unlugar
    @DELETE("/api/places/{id}")
    suspend fun deletePlace(@Path("id") id: Int): Response<Unit>

}