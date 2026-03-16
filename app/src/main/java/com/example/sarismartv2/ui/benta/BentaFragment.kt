package com.example.sarismartv2.ui.benta

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import android.widget.ArrayAdapter
import android.widget.AdapterView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.local.entity.Sale
import com.example.sarismartv2.databinding.FragmentBentaBinding
import com.example.sarismartv2.viewmodel.ProductViewModel
import com.example.sarismartv2.viewmodel.SaleViewModel

class BentaFragment : Fragment() {

    private var _binding: FragmentBentaBinding? = null
    private val binding get() = _binding!!

    private val saleViewModel: SaleViewModel by viewModels()
    private val productViewModel: ProductViewModel by viewModels()

    private var selectedProduct: Product? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBentaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Observe products and load them into Spinner
        productViewModel.allProducts.observe(viewLifecycleOwner) { products ->

            val productNames = products.map { it.name }

            val adapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                productNames
            )

            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

            binding.spinnerProducts.adapter = adapter

            binding.spinnerProducts.onItemSelectedListener =
                object : AdapterView.OnItemSelectedListener {

                    override fun onItemSelected(
                        parent: AdapterView<*>,
                        view: View?,
                        position: Int,
                        id: Long
                    ) {
                        selectedProduct = products[position]
                    }

                    override fun onNothingSelected(parent: AdapterView<*>) {}
                }
        }

        // Sell button
        binding.btnSell.setOnClickListener {

            val product = selectedProduct

            if (product == null) {
                Toast.makeText(requireContext(), "Select a product", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val quantity = binding.etQuantity.text.toString().toIntOrNull() ?: 0

            if (quantity <= 0) {
                Toast.makeText(requireContext(), "Enter valid quantity", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (quantity > product.stock) {
                Toast.makeText(requireContext(), "Not enough stock", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sale = Sale(
                productId = product.id,
                productName = product.name,
                quantity = quantity,
                totalPriceCents = product.priceCents * quantity
            )

            saleViewModel.insert(sale)

            productViewModel.updateStock(
                productId = product.id,
                newStock = product.stock - quantity
            )

            Toast.makeText(requireContext(), "Sale Completed!", Toast.LENGTH_SHORT).show()

            binding.etQuantity.text.clear()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}