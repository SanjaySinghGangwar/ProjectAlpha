package dev.sanjaygangwar.tempproject.repository.online.api

import dev.sanjaygangwar.tempproject.models.data.GetAllCharacterDataClass
import dev.sanjaygangwar.tempproject.models.entity.ProductList
import dev.sanjaygangwar.tempproject.models.entity.Products
import retrofit2.Response
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface APIService {

    @GET("characters")
    suspend fun getAllCharacters(): Response<GetAllCharacterDataClass>


    // todo :: need to make this dynamic limit
    @GET("products?limit=10")
    suspend fun getAllProducts(): Response<ArrayList<Products>>


    // todo :: need to add the dynamic part here also
    @GET("products/4")
    suspend fun getProductDetails(): Response<Products>
}