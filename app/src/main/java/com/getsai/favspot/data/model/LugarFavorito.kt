package com.getsai.favspot.data.model
import com.google.gson.annotations.SerializedName
data class LugarFavorito (
    @SerializedName("id")
    val id: Int,

    @SerializedName("name")
    val name: String,// nombre del lugar

    @SerializedName("latitude")
    val latitude: Double, // para la cordenadas del gps

    @SerializedName("longitude")
    val longitude: Double, // para cordenadas dle gps

    @SerializedName("notes")
    val notes: String? = null, // para notas adicionales

    @SerializedName("icon")
    val icon: String? = null, // para el emoji que represente el lugar ejemplo un emoji de restaurante xd

    // esta parte es donde va la direccion web de donde esta la foto que se mostrara, por ejemplo cuando le de en ver detalles del lugar ahi se mostrar la imagen como de restaurante o de el lugar en especidifico
    @SerializedName("image_url")
    val imageUrl: String? = null // url completa de la imagen. esto es opcional
)