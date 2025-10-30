package com.ica.post4db


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ica.post4db.databinding.ItemWargaBinding

class WargaAdapter(private var list: List<Warga>) :
    RecyclerView.Adapter<WargaAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemWargaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWargaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val warga = list[position]
        holder.binding.tvNama.text = "Nama: ${warga.nama}"
        holder.binding.tvNIK.text = "NIK: ${warga.nik}"
        holder.binding.tvAlamat.text = "${warga.desa}, ${warga.kecamatan}, ${warga.kabupaten}"
        holder.binding.tvStatus.text = "Status: ${warga.statusPernikahan}"
    }

    fun updateData(newList: List<Warga>) {
        list = newList
        notifyDataSetChanged()
    }
}
