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
    val displayPrice: Double
        get() = priceCents / 100.0
}