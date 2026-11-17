package com.example.project_cintung

data class KontakModel(
    val nama: String,
    val nomor: String,
    val keterangan: String
)

val daftarKontak = listOf(
    KontakModel("Panggilan Darurat", "112", "Layanan darurat terpadu, belum tersedia di semua daerah"),
    KontakModel("Ambulans", "118 atau 119", "Nomor ambulans bisa berbeda di tiap daerah"),
    KontakModel("Basarnas", "115", "Pencarian dan pertolongan saat bencana atau kecelakaan"),
    KontakModel("Polisi", "110", "Laporan kejadian dan keamanan"),
    KontakModel("Pemadam Kebakaran", "113", "Kebakaran dan evakuasi")
)