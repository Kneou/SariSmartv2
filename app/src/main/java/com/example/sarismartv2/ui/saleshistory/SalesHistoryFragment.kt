package com.example.sarismartv2.ui.saleshistory

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.sarismartv2.databinding.FragmentSalesHistoryBinding
import com.example.sarismartv2.ui.saleshistory.SalesAdapter
import com.example.sarismartv2.viewmodel.SaleViewModel

class SalesHistoryFragment : Fragment() {

    private var _binding: FragmentSalesHistoryBinding? = null
    private val binding get() = _binding!!

    private val saleViewModel: SaleViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentSalesHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {

        val adapter = SalesAdapter()

        binding.recyclerSales.adapter = adapter
        binding.recyclerSales.layoutManager = LinearLayoutManager(requireContext())

        saleViewModel.allSales.observe(viewLifecycleOwner) {

            adapter.setSales(it)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}