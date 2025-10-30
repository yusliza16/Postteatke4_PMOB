package com.ica.post4db

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ica.post4db.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: WargaAdapter
    private val dao by lazy { WargaDatabase.getDatabase(this).wargaDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Isi spinner status pernikahan
        val listStatus = listOf("Belum Menikah", "Menikah", "Cerai")
        binding.spStatus.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, listStatus)

        // Atur RecyclerView
        adapter = WargaAdapter(emptyList())
        binding.rvWarga.layoutManager = LinearLayoutManager(this)
        binding.rvWarga.adapter = adapter

        // Observasi data dari database
        dao.getAllWarga().observe(this) {
            adapter.updateData(it)
        }

        // Tombol Simpan
        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString()
            val nik = binding.etNIK.text.toString()
            val kabupaten = binding.etKabupaten.text.toString()
            val kecamatan = binding.etKecamatan.text.toString()
            val desa = binding.etDesa.text.toString()
            val rt = binding.etRT.text.toString()
            val rw = binding.etRW.text.toString()
            val status = binding.spStatus.selectedItem.toString()

            // Ambil jenis kelamin dari RadioGroup
            val selectedId = binding.rgJenisKelamin.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val selectedRadio = findViewById<RadioButton>(selectedId)
            val jk = selectedRadio.text.toString()

            // Validasi input wajib diisi
            if (nama.isBlank() || nik.isBlank() || kabupaten.isBlank() || kecamatan.isBlank()
                || desa.isBlank() || rt.isBlank() || rw.isBlank()
            ) {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi NIK harus 16 angka
            if (!nik.all { it.isDigit() } || nik.length != 16) {
                Toast.makeText(this, "NIK harus terdiri dari 16 angka!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Simpan ke database
            val warga = Warga(
                nama = nama,
                nik = nik,
                kabupaten = kabupaten,
                kecamatan = kecamatan,
                desa = desa,
                rt = rt,
                rw = rw,
                jenisKelamin = jk,
                statusPernikahan = status
            )

            lifecycleScope.launch {
                dao.insert(warga)
                Toast.makeText(this@MainActivity, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                clearFields()
            }
        }

        // Tombol Reset (hapus semua data)
        binding.btnReset.setOnClickListener {
            lifecycleScope.launch {
                dao.deleteAll()
                Toast.makeText(this@MainActivity, "Semua data telah dihapus!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearFields() {
        binding.etNama.text.clear()
        binding.etNIK.text.clear()
        binding.etKabupaten.text.clear()
        binding.etKecamatan.text.clear()
        binding.etDesa.text.clear()
        binding.etRT.text.clear()
        binding.etRW.text.clear()
        binding.rgJenisKelamin.clearCheck()
        binding.spStatus.setSelection(0)
    }
}