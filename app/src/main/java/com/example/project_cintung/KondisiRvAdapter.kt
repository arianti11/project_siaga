package com.example.project_cintung

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.project_cintung.databinding.ItemKondisiRvBinding

class KondisiRvAdapter(
    private val kondisiList: List<KondisiModel>,
    private val onItemClick: (KondisiModel) -> Unit
) : RecyclerView.Adapter<KondisiRvAdapter.KondisiViewHolder>() {

    inner class KondisiViewHolder(val binding: ItemKondisiRvBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KondisiViewHolder {
        val binding = ItemKondisiRvBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return KondisiViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KondisiViewHolder, position: Int) {
        val item = kondisiList[position]
        with(holder.binding) {
            tvNamaKondisi.text = item.nama
            tvRingkasanKondisi.text = item.ringkasan
            Glide.with(holder.itemView.context)
                .load(item.iconRes)
                .into(imgKondisi)
            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount(): Int = kondisiList.size
}