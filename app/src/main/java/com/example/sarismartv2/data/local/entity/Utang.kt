package com.example.sarismartv2.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "com/example/sarismartv2/ui/Utang")
data class Utang(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val customerName: String,

    val amountCents: Long,

    val dateCreated: Long = System.currentTimeMillis(),

    val isPaid: Boolean = false
) {
    init {
        require(customerName.isNotBlank()) { "Customer name cannot be empty" }
        require(amountCents >= 0) { "Utang amount cannot be negative" }
    }
}