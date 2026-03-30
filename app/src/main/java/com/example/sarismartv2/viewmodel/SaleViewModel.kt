package com.example.sarismartv2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.sarismartv2.data.local.AppDatabase
import com.example.sarismartv2.data.local.entity.Sale
import com.example.sarismartv2.data.remote.RetrofitInstance
import com.example.sarismartv2.data.repository.SaleRepository
import kotlinx.coroutines.launch

class SaleViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SaleRepository
    val allSales: LiveData<List<Sale>>

    init {
        val saleDao = AppDatabase.getDatabase(application).saleDao()
        val apiService = RetrofitInstance.api
        repository = SaleRepository(saleDao, apiService)
        allSales = repository.allSales.asLiveData()
    }

    fun insert(sale: Sale) = viewModelScope.launch {
        repository.insert(sale)
    }

    fun refreshSales() = viewModelScope.launch {
        repository.refreshSales()
    }
}