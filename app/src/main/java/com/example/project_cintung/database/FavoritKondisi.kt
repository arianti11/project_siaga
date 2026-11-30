
package com.example.project_cintung.database

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "favorit_kondisi",
    indices = [
        Index(value = ["kondisiId"], unique = true)
    ]
)
data class FavoritKondisi(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val kondisiId: String,

    val namaKondisi: String,

    val kategori: String,

    val tanggalDisimpan: Long = System.currentTimeMillis()
)
