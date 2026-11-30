
package com.example.project_cintung

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.project_cintung.database.FavoritKondisi
import com.example.project_cintung.databinding.ItemFavoritBinding

class FavoritAdapter(
    private val onItemClick: (FavoritKondisi) -> Unit,
    private val onHapusClick: (FavoritKondisi) -> Unit
) : ListAdapter<FavoritKondisi, FavoritAdapter.FavoritViewHolder>(
    DiffCallback()
) {

    inner class FavoritViewHolder(
        val binding: ItemFavoritBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoritViewHolder {

        val binding = ItemFavoritBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FavoritViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FavoritViewHolder,
        position: Int
    ) {

        val favorit = getItem(position)

        with(holder.binding) {

            tvNamaFavorit.text = favorit.namaKondisi
            tvKategoriFavorit.text = favorit.kategori

            root.setOnClickListener {
                onItemClick(favorit)
            }

            btnHapus.setOnClickListener {
                onHapusClick(favorit)
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<FavoritKondisi>() {

        override fun areItemsTheSame(
            oldItem: FavoritKondisi,
            newItem: FavoritKondisi
        ): Boolean {
            return oldItem.kondisiId == newItem.kondisiId
        }

        override fun areContentsTheSame(
            oldItem: FavoritKondisi,
            newItem: FavoritKondisi
        ): Boolean {
            return oldItem == newItem
        }
    }
}