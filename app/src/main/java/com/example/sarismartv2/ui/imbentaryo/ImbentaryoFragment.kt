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
import com.example.sarismartv2.databinding.FragmentImbentaryoBinding
import com.example.sarismartv2.viewmodel.ProductViewModel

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

            val name = binding.etProductName.text.toString().trim()
            val price = binding.etPrice.text.toString().toLongOrNull() ?: 0
            val stock = binding.etStock.text.toString().toIntOrNull() ?: 0

            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Enter product name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val product = Product(
                name = name,
                priceCents = price * 100,
                stock = stock
            )

            productViewModel.insert(product)

            Toast.makeText(requireContext(), "Product Saved!", Toast.LENGTH_SHORT).show()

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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}