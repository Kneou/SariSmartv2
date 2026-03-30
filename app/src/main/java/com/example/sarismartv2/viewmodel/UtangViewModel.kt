package com.example.sarismartv2.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.sarismartv2.data.local.AppDatabase
import com.example.sarismartv2.data.local.entity.Utang
import com.example.sarismartv2.data.remote.RetrofitInstance
import com.example.sarismartv2.data.repository.UtangRepository
import kotlinx.coroutines.launch

class UtangViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UtangRepository
    val unpaidUtang: LiveData<List<Utang>>
    val totalUnpaid: LiveData<Long?>

    init {
        val utangDao = AppDatabase.getDatabase(application).utangDao()
        val apiService = RetrofitInstance.api
        repository = UtangRepository(utangDao, apiService)
        unpaidUtang = repository.unpaidUtang.asLiveData()
        totalUnpaid = repository.totalUnpaid.asLiveData()
    }

    fun insert(utang: Utang) = viewModelScope.launch {
        repository.insert(utang)
    }

    fun update(utang: Utang) = viewModelScope.launch {
        repository.update(utang)
    }

    fun delete(utang: Utang) = viewModelScope.launch {
        repository.delete(utang)
    }

    fun refreshUtangs() = viewModelScope.launch {
        repository.refreshUtangs()
    }
}