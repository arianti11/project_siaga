package com.example.project_cintung

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.project_cintung.databinding.FragmentTabKontakBinding

class TabKontakFragment : Fragment() {
    private var _binding: FragmentTabKontakBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentTabKontakBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val kontakAdapter = KontakAdapter(daftarKontak) { selectedItem ->
            Toast.makeText(
                requireContext(),
                "Nomor ${selectedItem.nama}: ${selectedItem.nomor}",
                Toast.LENGTH_SHORT
            ).show()
        }
        binding.rvKontak.apply {
            // Mode Linear
            layoutManager = LinearLayoutManager(requireContext())
            adapter = kontakAdapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}