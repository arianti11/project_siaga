package com.example.project_cintung

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.project_cintung.databinding.ActivityPengenalanBinding

class PengenalanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPengenalanBinding
    private var ulang = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityPengenalanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // true jika dibuka lagi dari menu Profil
        ulang = intent.getBooleanExtra("EXTRA_ULANG", false)

        val fragmentsList = listOf(
            PengenalanKondisiFragment(),
            PengenalanPanduanFragment(),
            PengenalanBantuanFragment()
        )
        val adapter = PengenalanFragmentAdapter(this, fragmentsList)
        binding.pengenalanViewPager.adapter = adapter
        binding.dotIndicator.attachTo(binding.pengenalanViewPager)

        binding.btnLewati.setOnClickListener {
            lanjutKeMasuk()
        }
    }

    fun lanjutKeMasuk() {
        if (ulang) {
            finish()
        } else {
            val sharedPref = getSharedPreferences("user_pref", MODE_PRIVATE)
            val editor = sharedPref.edit()
            editor.putBoolean("isTutorialSelesai", true)
            editor.apply()

            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}