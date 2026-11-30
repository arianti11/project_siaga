
package com.example.project_cintung.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoritDao {

    // Menyimpan kondisi ke daftar favorit
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun tambahFavorit(favorit: FavoritKondisi)

    // Mengambil seluruh data favorit
    @Query("SELECT * FROM favorit_kondisi ORDER BY tanggalDisimpan DESC")
    fun getSemuaFavorit(): Flow<List<FavoritKondisi>>

    // Memeriksa apakah kondisi sudah menjadi favorit
    @Query("SELECT EXISTS(SELECT 1 FROM favorit_kondisi WHERE kondisiId = :kondisiId)")
    suspend fun cekFavorit(kondisiId: String): Boolean

    // Menghapus kondisi dari daftar favorit
    @Query("DELETE FROM favorit_kondisi WHERE kondisiId = :kondisiId")
    suspend fun hapusFavorit(kondisiId: String)

    // Menghapus seluruh data favorit
    @Query("DELETE FROM favorit_kondisi")
    suspend fun hapusSemuaFavorit()
}
