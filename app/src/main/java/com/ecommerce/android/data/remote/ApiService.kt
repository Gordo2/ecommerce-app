package com.ecommerce.android.data.remote

import com.ecommerce.android.data.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    
    // Authentication
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<ApiResponse<AuthResponse>>
    
    @GET("auth/me")
    suspend fun getCurrentUser(): Response<ApiResponse<User>>
    
    // Products
    @GET("products")
    suspend fun getProducts(
        @Query("search") search: String? = null,
        @Query("category") category: String? = null,
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 20
    ): Response<ApiResponse<PageResponse<Product>>>
    
    @GET("products/{id}")
    suspend fun getProductById(@Path("id") id: Long): Response<ApiResponse<Product>>
    
    // Cart
    @GET("cart")
    suspend fun getCart(): Response<ApiResponse<Cart>>
    
    @POST("cart/items")
    suspend fun addToCart(@Body request: AddToCartRequest): Response<ApiResponse<Cart>>
    
    @PUT("cart/items/{itemId}")
    suspend fun updateCartItem(
        @Path("itemId") itemId: Long,
        @Query("quantity") quantity: Int
    ): Response<ApiResponse<Cart>>
    
    @DELETE("cart/items/{itemId}")
    suspend fun removeFromCart(@Path("itemId") itemId: Long): Response<ApiResponse<Cart>>
    
    // Orders
    @POST("orders/checkout")
    suspend fun checkout(@Body request: CheckoutRequest): Response<ApiResponse<Order>>
    
    @GET("orders")
    suspend fun getOrders(
        @Query("page") page: Int = 0,
        @Query("size") size: Int = 10
    ): Response<ApiResponse<PageResponse<Order>>>
    
    @GET("orders/{id}")
    suspend fun getOrderById(@Path("id") id: Long): Response<ApiResponse<Order>>
    
    // Payments
    @POST("payments/mpesa/initiate")
    suspend fun initiateMpesaPayment(
        @Query("orderId") orderId: Long,
        @Query("phoneNumber") phoneNumber: String
    ): Response<ApiResponse<Any>>
    
    @GET("payments/{orderId}")
    suspend fun getPaymentStatus(@Path("orderId") orderId: Long): Response<ApiResponse<Any>>
    
    // Notifications
    @POST("notifications/register-token")
    suspend fun registerFcmToken(
        @Query("token") token: String,
        @Query("deviceType") deviceType: String = "ANDROID"
    ): Response<ApiResponse<Any>>
}
