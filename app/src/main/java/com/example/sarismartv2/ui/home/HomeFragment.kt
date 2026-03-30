package com.example.sarismartv2.ui.home

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.remote.RetrofitInstance
import com.example.sarismartv2.databinding.FragmentHomeBinding
import com.google.firebase.database.FirebaseDatabase
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        testFirebase()   // optional
        fetchProducts()  // REAL DATA
    }

    // Firebase test (optional only)
    private fun testFirebase() {
        val database = FirebaseDatabase.getInstance(
            "https://sarismart-69219-default-rtdb.asia-southeast1.firebasedatabase.app"
        )

        database.getReference("test")
            .push()
            .setValue("Hello from SariSmart")
            .addOnSuccessListener {
                Log.d("HomeFragment", "🔥 FIREBASE OK")
            }
            .addOnFailureListener {
                Log.e("HomeFragment", "❌ FIREBASE ERROR: ${it.message}")
            }
    }

    // MAIN DATA (FROM YOUR MYSQL)
    private fun fetchProducts() {
        RetrofitInstance.api.getProducts().enqueue(object : Callback<List<Product>> {

            override fun onResponse(
                call: Call<List<Product>>,
                response: Response<List<Product>>
            ) {
                if (response.isSuccessful && response.body() != null) {

                    val products = response.body()!!

                    Log.d("API", "Products: $products")

                    try {
                        val lowStockCount = products.count { it.stock < 5 }
                        val totalSalesCents = products.sumOf { it.priceCents }

                        binding.tvLowStock.text = lowStockCount.toString()
                        binding.tvTodaySales.text = "₱${totalSalesCents / 100.0}"
                        binding.tvTotalUtang.text = "₱0"

                    } catch (e: Exception) {
                        Log.e("DATA_ERROR", e.message.toString())
                    }
                } else {
                    Log.e("API", "Response empty")
                }
            }

            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                Log.e("API", "❌ ERROR: ${t.message}")
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
