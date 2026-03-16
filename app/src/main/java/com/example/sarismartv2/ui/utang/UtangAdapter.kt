package com.example.sarismartv2.ui.utang

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.sarismartv2.R
import com.example.sarismartv2.data.local.entity.Utang

class UtangAdapter(
    private val onPayClick: (Utang) -> Unit
) : RecyclerView.Adapter<UtangAdapter.UtangViewHolder>() {

    private var utangList: List<Utang> = emptyList()

    class UtangViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val tvCustomer: TextView = itemView.findViewById(R.id.tvCustomer)
        val tvProduct: TextView = itemView.findViewById(R.id.tvProduct)
        val tvAmount: TextView = itemView.findViewById(R.id.tvAmount)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnPay: Button = itemView.findViewById(R.id.btnPay)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UtangViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_utang, parent, false)

        return UtangViewHolder(view)
    }

    override fun getItemCount(): Int = utangList.size

    override fun onBindViewHolder(holder: UtangViewHolder, position: Int) {

        val utang = utangList[position]

        holder.tvCustomer.text = utang.customerName
        holder.tvProduct.text = utang.productName
        holder.tvAmount.text = "₱${utang.totalPriceCents / 100}"
        holder.tvStatus.text = if (utang.isPaid) "PAID" else "UNPAID"

        holder.btnPay.visibility = if (utang.isPaid) View.GONE else View.VISIBLE

        holder.btnPay.setOnClickListener {
            onPayClick(utang)
        }
    }

    fun setUtang(list: List<Utang>) {

        utangList = list
        notifyDataSetChanged()
    }
}