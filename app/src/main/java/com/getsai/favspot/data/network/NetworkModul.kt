package com.getsai.favspot.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object NetworkModul {

    // en esta parte va la url del servidor. Es el ejecute el codigo de python que les pase. pero ese codigo en teoria
    // solo lo tendria el que use su compu como servidor pero al igual tambien pueden usar sus compus como servidor si quieren.
    //Lap ip que les pase la pegan en donde esta el BASE_URL por que la que esta ahorita no sirve
    private const val BASE_URL = "http://10.0.2.2:5000/"

    // instancia de retrofit
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

   // esta es la instancia para hacer llamadas al serividor.
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}