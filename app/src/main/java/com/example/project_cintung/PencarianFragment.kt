package com.example.project_cintung

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.project_cintung.databinding.FragmentPencarianBinding
import com.google.android.material.chip.Chip

class PencarianFragment : Fragment() {
    private var _binding: FragmentPencarianBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: KondisiAdapter
    private var kategoriDipilih = "Semua"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentPencarianBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        (requireActivity() as AppCompatActivity).setSupportActionBar(binding.toolbar)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = "Pencarian"

        adapter = KondisiAdapter(requireContext(), ArrayList(daftarKondisi))
        binding.listPencarian.adapter = adapter
        binding.tvHasil.text = "${daftarKondisi.size} kondisi tersedia"

        binding.btnCari.setOnClickListener {
            terapkanFilter()
        }
        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            val selectedChipId = checkedIds.firstOrNull() // ambil id chip yang dipilih
            if (selectedChipId != null) {
                val chip = group.findViewById<Chip>(selectedChipId)
                Toast.makeText(requireContext(), "Filter: ${chip.text}", Toast.LENGTH_SHORT).show()
                kategoriDipilih = chip.text.toString()
                // Lakukan logika filter di sini
                terapkanFilter()
            }
        }
    }
    private fun terapkanFilter() {
        val kata = binding.etCari.text.toString().trim()

        val hasil = daftarKondisi.filter {
            (kategoriDipilih == "Semua" || it.kategori == kategoriDipilih) &&
                    (it.nama.contains(kata, ignoreCase = true) ||
                            it.ringkasan.contains(kata, ignoreCase = true))
        }

        adapter.clear()
        adapter.addAll(hasil)

        binding.tvHasil.text = when {
            hasil.isEmpty() -> "Kondisi tidak ditemukan"
            kata.isEmpty() -> "${hasil.size} kondisi tersedia"
            else -> "${hasil.size} hasil untuk \"$kata\""
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}