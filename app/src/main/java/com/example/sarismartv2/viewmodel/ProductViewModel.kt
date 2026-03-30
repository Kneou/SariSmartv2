package com.example.sarismartv2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.sarismartv2.data.local.AppDatabase
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.remote.RetrofitInstance
import com.example.sarismartv2.data.repository.ProductRepository
import kotlinx.coroutines.launch


class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRepository
    val allProducts: LiveData<List<Product>>

    init {
        val productDao = AppDatabase.getDatabase(application).productDao()
        val apiService = RetrofitInstance.api
        repository = ProductRepository(productDao, apiService)
        allProducts = repository.allProducts.asLiveData()
    }

    fun insert(product: Product) = viewModelScope.launch {
        repository.insert(product)
    }

    fun update(product: Product) = viewModelScope.launch {
        repository.update(product)
    }

    fun delete(product: Product) = viewModelScope.launch {
        repository.delete(product)
    }

    fun updateStock(productId: Long, newStock: Int) = viewModelScope.launch {
        repository.updateStock(productId, newStock)
    }

    fun refreshProducts() = viewModelScope.launch {
        repository.refreshProducts()
    }
}