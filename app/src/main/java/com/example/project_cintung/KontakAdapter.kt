package com.example.project_cintung

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.project_cintung.databinding.ItemKontakBinding

class KontakAdapter(
    private val kontakList: List<KontakModel>,
    private val onItemClick: (KontakModel) -> Unit
) : RecyclerView.Adapter<KontakAdapter.KontakViewHolder>() {

    inner class KontakViewHolder(val binding: ItemKontakBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KontakViewHolder {
        val binding = ItemKontakBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return KontakViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KontakViewHolder, position: Int) {
        val item = kontakList[position]
        with(holder.binding) {
            tvNamaKontak.text = item.nama
            tvNomorKontak.text = item.nomor
            tvKeteranganKontak.text = item.keterangan
            root.setOnClickListener { onItemClick(item) }
        }
    }

    override fun getItemCount(): Int = kontakList.size
}