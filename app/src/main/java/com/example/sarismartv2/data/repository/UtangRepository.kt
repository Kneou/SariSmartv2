package com.example.sarismartv2.data.repository

import com.example.sarismartv2.data.local.dao.UtangDao
import com.example.sarismartv2.data.local.entity.Utang
import com.example.sarismartv2.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class UtangRepository(
    private val utangDao: UtangDao,
    private val apiService: ApiService
) {

    val unpaidUtang: Flow<List<Utang>> = utangDao.getUnpaidUtang()
    val totalUnpaid: Flow<Long?> = utangDao.getTotalUnpaid()

    suspend fun insert(utang: Utang) {
        try {
            val createdUtang = apiService.createUtang(utang)
            utangDao.insert(createdUtang)
        } catch (e: Exception) {
            utangDao.insert(utang)
        }
    }

    suspend fun update(utang: Utang) {
        try {
            apiService.updateUtang(utang.id, utang)
            utangDao.update(utang)
        } catch (e: Exception) {
            utangDao.update(utang)
        }
    }

    suspend fun delete(utang: Utang) {
        try {
            apiService.deleteUtang(utang.id)
            utangDao.delete(utang)
        } catch (e: Exception) {
            utangDao.delete(utang)
        }
    }

    suspend fun refreshUtangs() {
        try {
            val remoteUtangs = apiService.getUtangs()
            remoteUtangs.forEach { utang ->
                utangDao.insert(utang)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}