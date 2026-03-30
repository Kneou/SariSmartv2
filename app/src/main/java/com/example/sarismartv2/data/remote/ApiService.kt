package com.example.sarismartv2.data.remote

import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.local.entity.Sale
import com.example.sarismartv2.data.local.entity.Utang
import retrofit2.http.*
import retrofit2.Call

interface ApiService {

    @GET("get_products.php")
    fun getProducts(): Call<List<Product>>

    @FormUrlEncoded
    @POST("insert_product.php")
    fun insertProduct(
        @Field("name") name: String,
        @Field("price") price: Long,
        @Field("stock") stock: Int
    ): Call<String>

    @POST("insert_sale.php")
    suspend fun createSale(@Body sale: Sale): Sale

    @GET("get_sales.php")
    suspend fun getSales(): List<Sale>

    @POST("insert_utang.php")
    suspend fun createUtang(@Body utang: Utang): Utang

    @GET("get_utangs.php")
    suspend fun getUtangs(): List<Utang>

    @PUT("update_utang.php")
    suspend fun updateUtang(@Query("id") id: Long, @Body utang: Utang)

    @DELETE("delete_utang.php")
    suspend fun deleteUtang(@Query("id") id: Long)




}

