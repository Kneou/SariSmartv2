package com.example.sarismartv2.data.local.dao

import androidx.room.*
import com.example.sarismartv2.data.local.entity.Sale
import kotlinx.coroutines.flow.Flow

@Dao
interface SaleDao {

    @Insert
    suspend fun insert(sale: Sale)

    @Query("SELECT * FROM sales ORDER BY timestamp DESC")
    fun getAllSales(): Flow<List<Sale>>

    @Query("SELECT SUM(totalPriceCents) FROM sales")
    fun getTotalSales(): Flow<Long?>


}
