package com.example.sarismartv2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "utang")
data class Utang(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val customerName: String,

    val productName: String,

    val quantity: Int,

    val totalPriceCents: Long,

    val dateCreated: Long = System.currentTimeMillis(),

    val isPaid: Boolean = false
) {
    init {
        require(customerName.isNotBlank()) { "Customer name cannot be empty" }
        require(productName.isNotBlank()) { "Product name cannot be empty" }
        require(quantity > 0) { "Quantity must be greater than zero" }
        require(totalPriceCents >= 0) { "Total price cannot be negative" }
    }
}