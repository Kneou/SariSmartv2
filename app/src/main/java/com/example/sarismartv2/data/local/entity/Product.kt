package com.example.sarismartv2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val name: String,

    val priceCents: Long,

    val stock: Int
) {
    init {
        require(name.isNotBlank()) { "Product name cannot be empty" }
        require(priceCents >= 0) { "Price cannot be negative" }
        require(stock >= 0) { "Stock cannot be negative" }
    }

    val displayPrice: Double
        get() = priceCents / 100.0
}