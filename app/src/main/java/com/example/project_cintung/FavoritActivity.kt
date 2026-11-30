
package com.example.project_cintung

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project_cintung.database.AppDatabase
import com.example.project_cintung.databinding.ActivityFavoritBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class FavoritActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFavoritBinding
    private lateinit var favoritAdapter: FavoritAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityFavoritBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Mengatur Toolbar
        setSupportActionBar(binding.toolbar)

        supportActionBar?.apply {
            title = "Favorit Panduan"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }

        // Mengakses DAO
        val favoritDao = AppDatabase
            .getDatabase(this)
            .favoritDao()

        // Membuat Adapter
        favoritAdapter = FavoritAdapter(
            onItemClick = { favorit ->
                bukaDetailFavorit(favorit.kondisiId)
            },
            onHapusClick = { favorit ->
                hapusFavorit(
                    favoritDao,
                    favorit.kondisiId,
                    favorit.namaKondisi
                )
            }
        )

        // Mengatur RecyclerView
        binding.rvFavorit.apply {
            layoutManager = LinearLayoutManager(this@FavoritActivity)
            adapter = favoritAdapter
        }

        // Mengamati perubahan data Room
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                favoritDao.getSemuaFavorit().collect { dataFavorit ->

                    favoritAdapter.submitList(dataFavorit)

                    if (dataFavorit.isEmpty()) {
                        binding.tvKosong.visibility = android.view.View.VISIBLE
                        binding.rvFavorit.visibility = android.view.View.GONE
                    } else {
                        binding.tvKosong.visibility = android.view.View.GONE
                        binding.rvFavorit.visibility = android.view.View.VISIBLE
                    }
                }
            }
        }
    }

    // Membuka panduan berdasarkan ID kondisi
    private fun bukaDetailFavorit(kondisiId: String) {

        val nomor = kondisiId.removePrefix("K").toIntOrNull()

        if (nomor == null || nomor !in 1..daftarKondisi.size) {
            Snackbar.make(
                binding.root,
                "Data panduan tidak ditemukan",
                Snackbar.LENGTH_SHORT
            ).show()
            return
        }

        val kondisi = daftarKondisi[nomor - 1]

        bukaPanduan(this, kondisi)
    }

    // Menghapus data favorit
    private fun hapusFavorit(
        favoritDao: com.example.project_cintung.database.FavoritDao,
        kondisiId: String,
        namaKondisi: String
    ) {

        MaterialAlertDialogBuilder(this)
            .setTitle("Hapus Favorit")
            .setMessage("Hapus $namaKondisi dari daftar favorit?")
            .setPositiveButton("Hapus") { dialog, _ ->

                lifecycleScope.launch {
                    favoritDao.hapusFavorit(kondisiId)

                    Snackbar.make(
                        binding.root,
                        "$namaKondisi berhasil dihapus",
                        Snackbar.LENGTH_SHORT
                    ).show()
                }

                dialog.dismiss()
            }
            .setNegativeButton("Batal") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}