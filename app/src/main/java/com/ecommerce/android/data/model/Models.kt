package com.ecommerce.android.data.model

data class Product(
    val id: Long,
    val name: String,
    val description: String?,
    val price: Double,
    val category: String,
    val imageUrls: List<String>?,
    val stock: Int
)

data class User(
    val id: Long,
    val email: String,
    val name: String,
    val profileImageUrl: String?,
    val role: String
)

data class CartItem(
    val id: Long,
    val product: Product,
    val quantity: Int,
    val itemTotal: Double
)

data class Cart(
    val id: Long,
    val items: List<CartItem>,
    val subtotal: Double,
    val deliveryFee: Double,
    val total: Double
)

data class Order(
    val id: Long,
    val status: String,
    val deliveryAddress: String,
    val deliveryLatitude: Double,
    val deliveryLongitude: Double,
    val contactPhone: String,
    val paymentMethod: String,
    val paymentStatus: String,
    val totalAmount: Double,
    val orderItems: List<OrderItem>,
    val createdAt: String
)

data class OrderItem(
    val id: Long,
    val productId: Long,
    val productName: String,
    val productPrice: Double,
    val quantity: Int,
    val itemTotal: Double
)

data class LoginRequest(
    val email: String,
    val password: String
)

data class AuthResponse(
    val token: String,
    val refreshToken: String,
    val user: User
)

data class ApiResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T?
)

data class AddToCartRequest(
    val productId: Long,
    val quantity: Int
)

data class CheckoutRequest(
    val deliveryAddress: String,
    val deliveryLatitude: Double,
    val deliveryLongitude: Double,
    val contactPhone: String,
    val paymentMethod: String,
    val mpesaPhoneNumber: String?
)

data class PageResponse<T>(
    val content: List<T>,
    val totalPages: Int,
    val totalElements: Long,
    val size: Int,
    val number: Int
)
