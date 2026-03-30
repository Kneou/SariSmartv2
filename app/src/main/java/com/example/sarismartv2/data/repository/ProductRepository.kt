package com.example.sarismartv2.data.repository

import com.example.sarismartv2.data.local.dao.ProductDao
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.remote.ApiService
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val productDao: ProductDao,
    private val apiService: ApiService // Keeping for backward compatibility if needed, but focusing on Firebase
) {

    private val firebaseDatabase = FirebaseDatabase.getInstance()
    private val productsRef = firebaseDatabase.getReference("products")

    val allProducts: Flow<List<Product>> = productDao.getAllProducts()

    suspend fun insert(product: Product) {
        // 1. Save to Room (LOCAL)
        val newId = productDao.insert(product)
        val productWithId = product.copy(id = newId)

        // 2. Sync to Firebase (REMOTE)
        syncToFirebase(productWithId)
    }

    suspend fun update(product: Product) {
        // 1. Update Room (LOCAL)
        productDao.update(product)

        // 2. Sync to Firebase (REMOTE)
        syncToFirebase(product)
    }

    suspend fun delete(product: Product) {
        // 1. Delete from Room (LOCAL)
        productDao.delete(product)

        // 2. Delete from Firebase (REMOTE)
        productsRef.child(product.id.toString()).removeValue()
    }

    private fun syncToFirebase(product: Product) {
        // Use the Room ID as the key in Firebase to keep them linked
        productsRef.child(product.id.toString()).setValue(product)
            .addOnFailureListener {
                // Log failure or handle retry logic if needed
            }
    }

    suspend fun updateStock(productId: Long, newStock: Int) {
        val product = productDao.getProductById(productId)
        if (product != null) {
            val updatedProduct = product.copy(stock = newStock)
            update(updatedProduct)
        }
    }

    suspend fun refreshProducts() {
        // This could be used to fetch from Firebase and update Room
        // For now, keeping the structure
    }
}