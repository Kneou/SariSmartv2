package com.example.sarismartv2.ui.saleshistory

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sarismartv2.R
import com.example.sarismartv2.data.local.entity.Sale

class SalesAdapter : RecyclerView.Adapter<SalesAdapter.SalesViewHolder>() {

    private var sales: List<Sale> = emptyList()

    class SalesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvProduct: TextView = itemView.findViewById(R.id.tvProduct)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SalesViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_sale, parent, false)

        return SalesViewHolder(view)
    }

    override fun getItemCount(): Int = sales.size

    override fun onBindViewHolder(holder: SalesViewHolder, position: Int) {

        val sale = sales[position]

        holder.tvProduct.text = sale.productName
        holder.tvQuantity.text = "Quantity: ${sale.quantity}"
        holder.tvPrice.text = "₱${sale.totalPriceCents / 100}"
    }

    fun setSales(list: List<Sale>) {

        sales = list
        notifyDataSetChanged()
    }
}