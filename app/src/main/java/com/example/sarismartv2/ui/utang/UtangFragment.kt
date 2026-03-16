package com.example.sarismartv2.ui.utang

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sarismartv2.data.local.entity.Product
import com.example.sarismartv2.data.local.entity.Utang
import com.example.sarismartv2.databinding.FragmentUtangBinding
import com.example.sarismartv2.viewmodel.ProductViewModel
import com.example.sarismartv2.viewmodel.UtangViewModel

class UtangFragment : Fragment() {

    private var _binding: FragmentUtangBinding? = null
    private val binding get() = _binding!!

    private val utangViewModel: UtangViewModel by viewModels()
    private val productViewModel: ProductViewModel by viewModels()

    private var selectedProduct: Product? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?
        ,savedInstanceState: Bundle?
    ): View {

        _binding = FragmentUtangBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        super.onViewCreated(view, savedInstanceState)

        // LOAD PRODUCTS INTO SPINNER
        productViewModel.allProducts.observe(viewLifecycleOwner) { products ->

            if (products.isEmpty()) {
                Toast.makeText(requireContext(), "No products in inventory", Toast.LENGTH_SHORT).show()
                return@observe
            }

            val productNames = products.map { it.name }

            val spinnerAdapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                productNames
            )

            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

            binding.spinnerUtangProduct.adapter = spinnerAdapter

            binding.spinnerUtangProduct.onItemSelectedListener =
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

        // UTANG LIST ADAPTER
        val adapter = UtangAdapter { utang ->

            val updated = utang.copy(isPaid = true)
            utangViewModel.update(updated)

            Toast.makeText(requireContext(), "Utang Paid", Toast.LENGTH_SHORT).show()
        }

        binding.recyclerUtang.adapter = adapter
        binding.recyclerUtang.layoutManager = LinearLayoutManager(requireContext())

        utangViewModel.unpaidUtang.observe(viewLifecycleOwner) {

            adapter.setUtang(it)
        }

        // ADD UTANG BUTTON
        binding.btnAddUtang.setOnClickListener {

            val customer = binding.etCustomerName.text.toString().trim()
            val product = selectedProduct
            val quantity = binding.etUtangQuantity.text.toString().toIntOrNull() ?: 0

            if (customer.isEmpty()) {
                Toast.makeText(requireContext(), "Enter customer name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (product == null) {
                Toast.makeText(requireContext(), "Select product", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (quantity <= 0) {
                Toast.makeText(requireContext(), "Enter quantity", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val utang = Utang(
                customerName = customer,
                productName = product.name,
                quantity = quantity,
                totalPriceCents = product.priceCents * quantity,
                isPaid = false
            )

            utangViewModel.insert(utang)

            Toast.makeText(requireContext(), "Utang Added", Toast.LENGTH_SHORT).show()

            binding.etCustomerName.text.clear()
            binding.etUtangQuantity.text.clear()
        }
    }

    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }
}