package com.example.sarismartv2.ui.imbentaryo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.remote.RetrofitInstance
import com.example.sarismartv2.databinding.FragmentImbentaryoBinding
import com.example.sarismartv2.viewmodel.ProductViewModel
import com.google.firebase.database.FirebaseDatabase
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ImbentaryoFragment : Fragment() {

    private var _binding: FragmentImbentaryoBinding? = null
    private val binding get() = _binding!!

    private val productViewModel: ProductViewModel by viewModels()

    private lateinit var adapter: ProductAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentImbentaryoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        adapter = ProductAdapter()

        binding.recyclerProducts.adapter = adapter
        binding.recyclerProducts.layoutManager = LinearLayoutManager(requireContext())

        // Observe database products
        productViewModel.allProducts.observe(viewLifecycleOwner) { products ->
            adapter.setProducts(products)
        }

        // Add product
        binding.btnAddProduct.setOnClickListener {

            val name = binding.etProductName.text.toString()

            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Enter product name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val price = binding.etPrice.text.toString().toLongOrNull() ?: 0
            val stock = binding.etStock.text.toString().toIntOrNull() ?: 0

            if (price <= 0) {
                Toast.makeText(requireContext(), "Enter a valid price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val product = Product(
                name = name,
                priceCents = price * 100,
                stock = stock
            )

            // ✅ ROOM SAVE
            productViewModel.insert(product)

            // ✅ FIREBASE SAVE
            val database = FirebaseDatabase.getInstance()
            val ref = database.getReference("products")

            ref.push().setValue(product)

            Toast.makeText(requireContext(), "Saved locally + Firebase!", Toast.LENGTH_SHORT).show()

            // ✅ MYSQL API SAVE
            sendToApi(name, price, stock)

            binding.etProductName.text.clear()
            binding.etPrice.text.clear()
            binding.etStock.text.clear()
        }

        // Swipe to delete
        val swipeToDelete = object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT) {

            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {

                val position = viewHolder.adapterPosition
                val product = adapter.getProductAt(position)

                productViewModel.delete(product)

                Toast.makeText(requireContext(), "Product Deleted", Toast.LENGTH_SHORT).show()
            }
        }

        ItemTouchHelper(swipeToDelete).attachToRecyclerView(binding.recyclerProducts)
    }

    private fun sendToApi(name: String, price: Long, stock: Int) {
        RetrofitInstance.api.insertProduct(name, price, stock).enqueue(object : Callback<String> {
            override fun onResponse(call: Call<String>, response: Response<String>) {
                if (response.isSuccessful) {
                    Toast.makeText(requireContext(), "MySQL Success: ${response.body()}", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "MySQL Error: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<String>, t: Throwable) {
                Toast.makeText(requireContext(), "MySQL Failure: ${t.message}", Toast.LENGTH_SHORT).show()
            }

        })
    }

    private fun fetchProductsFromApi() {

        RetrofitInstance.api.getProducts().enqueue(object : Callback<List<Product>> {

            override fun onResponse(
                call: Call<List<Product>>,
                response: Response<List<Product>>
            ) {
                response.body()?.let {
                    adapter.setProducts(it)
                }
            }

            override fun onFailure(call: Call<List<Product>>, t: Throwable) {
                println("FETCH ERROR: ${t.message}")
            }
        })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
