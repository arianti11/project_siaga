
package com.example.project_cintung

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.project_cintung.database.AppDatabase
import com.example.project_cintung.database.FavoritKondisi
import com.example.project_cintung.databinding.ActivityPanduanBinding
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class PanduanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPanduanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPanduanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        // Mengambil data dari Intent
        val kondisiId = intent.getStringExtra("EXTRA_ID") ?: ""
        val kategori = intent.getStringExtra("EXTRA_KATEGORI") ?: "Cedera"
        val nama = intent.getStringExtra("EXTRA_NAMA")
        val ringkasan = intent.getStringExtra("EXTRA_RINGKASAN")
        val langkah = intent.getStringExtra("EXTRA_LANGKAH")
        val bantuan = intent.getStringExtra("EXTRA_BANTUAN")
        val sumber = intent.getStringExtra("EXTRA_SUMBER")
        val url = intent.getStringExtra("EXTRA_URL")
        val nomor = intent.getIntExtra("EXTRA_NOMOR", 0)

        Log.w("PANDUAN", "Kondisi nomor $nomor: $nama")

        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = nama
            subtitle = "Panduan pertolongan pertama"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        binding.tvJudul.text = nama
        binding.tvRingkasan.text = ringkasan
        binding.tvLangkah.text = langkah
        binding.tvBantuan.text = bantuan
        binding.tvSumber.text = "Sumber: $sumber"

        // Mengakses Room Database
        val favoritDao = AppDatabase
            .getDatabase(this)
            .favoritDao()

        // Memeriksa status favorit
        lifecycleScope.launch {
            val sudahFavorit = favoritDao.cekFavorit(kondisiId)

            if (sudahFavorit) {
                binding.btnFavorit.text = "Hapus dari Favorit"
            } else {
                binding.btnFavorit.text = "Simpan ke Favorit"
            }
        }

        // Tombol Simpan dan Hapus Favorit
        binding.btnFavorit.setOnClickListener {

            lifecycleScope.launch {

                val sudahFavorit = favoritDao.cekFavorit(kondisiId)

                if (sudahFavorit) {

                    favoritDao.hapusFavorit(kondisiId)

                    binding.btnFavorit.text = "Simpan ke Favorit"

                    Snackbar.make(
                        binding.root,
                        "Panduan dihapus dari favorit",
                        Snackbar.LENGTH_SHORT
                    ).show()

                } else {

                    val favorit = FavoritKondisi(
                        kondisiId = kondisiId,
                        namaKondisi = nama ?: "",
                        kategori = kategori
                    )

                    favoritDao.tambahFavorit(favorit)

                    binding.btnFavorit.text = "Hapus dari Favorit"

                    Snackbar.make(
                        binding.root,
                        "Panduan berhasil disimpan ke favorit",
                        Snackbar.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // Tombol Baca Sumber
        binding.btnSumber.setOnClickListener {
            val intentWeb = Intent(this, WebViewActivity::class.java)
            intentWeb.putExtra("EXTRA_URL", url)
            startActivity(intentWeb)
        }

        // Tombol Bantuan
        binding.btnBantuan.setOnClickListener {
            Snackbar.make(
                binding.root,
                "Segera hubungi 112 jika kondisi berat",
                Snackbar.LENGTH_LONG
            ).setAction("OK") {
                Log.e("PANDUAN", "Snackbar ditutup")
            }.show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.panduan_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }

            R.id.action_bantuan -> {
                Toast.makeText(
                    this,
                    "Daftar nomor darurat ada di tab Bantuan",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            R.id.action_tentang -> {
                Toast.makeText(
                    this,
                    "FAST Rescue: panduan pertolongan pertama",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}