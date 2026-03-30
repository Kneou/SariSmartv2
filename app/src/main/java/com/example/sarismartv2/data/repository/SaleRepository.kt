package com.example.sarismartv2.data.repository

import com.example.sarismartv2.data.local.dao.SaleDao
import com.example.sarismartv2.data.local.entity.Sale
import com.example.sarismartv2.data.remote.ApiService
import kotlinx.coroutines.flow.Flow

class SaleRepository(
    private val saleDao: SaleDao,
    private val apiService: ApiService
) {

    val allSales: Flow<List<Sale>> = saleDao.getAllSales()
    val totalSales: Flow<Long?> = saleDao.getTotalSales()

    suspend fun insert(sale: Sale) {
        try {
            val createdSale = apiService.createSale(sale)
            saleDao.insert(createdSale)
        } catch (e: Exception) {
            saleDao.insert(sale)
        }
    }

    suspend fun refreshSales() {
        try {
            val remoteSales = apiService.getSales()
            remoteSales.forEach { sale ->
                saleDao.insert(sale)
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}