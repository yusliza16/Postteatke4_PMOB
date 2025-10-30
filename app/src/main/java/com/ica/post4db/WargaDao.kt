package com.ica.post4db

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface WargaDao {
    @Insert
    suspend fun insert(warga: Warga)

    @Query("DELETE FROM warga")
    suspend fun deleteAll()

    @Query("SELECT * FROM warga ORDER BY id ASC")
    fun getAllWarga(): LiveData<List<Warga>>
}