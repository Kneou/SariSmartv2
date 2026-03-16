package com.example.sarismartv2.data.repository

import com.example.sarismartv2.data.local.dao.UtangDao
import com.example.sarismartv2.data.local.entity.Utang
import kotlinx.coroutines.flow.Flow

class UtangRepository(private val utangDao: UtangDao) {

    val unpaidUtang: Flow<List<Utang>> = utangDao.getUnpaidUtang()
    val totalUnpaid: Flow<Long?> = utangDao.getTotalUnpaid()

    suspend fun insert(utang: Utang) {
        utangDao.insert(utang)
    }

    suspend fun update(utang: Utang) {
        utangDao.update(utang)
    }
}