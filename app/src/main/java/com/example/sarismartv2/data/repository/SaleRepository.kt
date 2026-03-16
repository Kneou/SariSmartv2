package com.example.sarismartv2.data.repository

import com.example.sarismartv2.data.local.dao.SaleDao
import com.example.sarismartv2.data.local.entity.Sale
import kotlinx.coroutines.flow.Flow

class SaleRepository(private val saleDao: SaleDao) {

    val allSales: Flow<List<Sale>> = saleDao.getAllSales()
    val totalSales: Flow<Long?> = saleDao.getTotalSales()

    suspend fun insert(sale: Sale) {
        saleDao.insert(sale)


    }
}