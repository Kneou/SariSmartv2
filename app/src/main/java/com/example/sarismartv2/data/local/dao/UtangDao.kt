package com.example.sarismartv2.data.local.dao

import androidx.room.*
import com.example.sarismartv2.data.local.entity.Utang
import kotlinx.coroutines.flow.Flow

@Dao
interface UtangDao {

    @Insert
    suspend fun insert(utang: Utang)

    @Update
    suspend fun update(utang: Utang)

    @Query("SELECT * FROM `com/example/sarismartv2/ui/Utang`tang WHERE isPaid = 0")
    fun getUnpaidUtang(): Flow<List<Utang>>

    @Query("SELECT SUM(amountCents) FROM `com/example/sarismartv2/ui/Utang`tang WHERE isPaid = 0")
    fun getTotalUnpaid(): Flow<Long?>
}