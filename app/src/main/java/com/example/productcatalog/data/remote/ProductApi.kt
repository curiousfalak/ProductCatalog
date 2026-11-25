package com.example.productcatalog.data.remote



import com.example.productcatalog.data.remote.dto.CategoryDto
import com.example.productcatalog.data.remote.dto.ProductDto
import com.example.productcatalog.data.remote.dto.ProductsResponseDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface ProductApi {

    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int = 0): ProductsResponseDto

    @GET("products/search")
    suspend fun searchProducts(
        @Query("q") query: String,
        @Query("limit") limit: Int = 0,
    ): ProductsResponseDto

    @GET("products/category/{slug}")
    suspend fun getProductsByCategory(
        @Path("slug") slug: String,
        @Query("limit") limit: Int = 0,
    ): ProductsResponseDto

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): ProductDto

    @GET("products/categories")
    suspend fun getCategories(): List<CategoryDto>
}
