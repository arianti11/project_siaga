package com.example.project_cintung

data class KondisiModel(
    val nama: String,
    val ringkasan: String,
    val iconRes: Int,
    val langkah: String,
    val bantuan: String,
    val sumber: String,
    val url: String,
    val kategori: String = "Cedera"
)