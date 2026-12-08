package com.romi.mysaya

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.romi.mysaya.model.Mahasiswa
import com.romi.mysaya.databinding.ItemMahasiswaBinding

class MahasiswaAdapter(
    private val onEditClick: (Mahasiswa) -> Unit,
    private val onDeleteClick: (Mahasiswa) -> Unit
) : ListAdapter<Mahasiswa, MahasiswaAdapter.ViewHolder>(DIFF_CALLBACK) {

    inner class ViewHolder(private val binding: ItemMahasiswaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(mhs: Mahasiswa) {
            binding.tvInitial.text = mhs.nama.firstOrNull()?.uppercase() ?: "?"
            binding.tvNama.text = mhs.nama
            binding.tvNim.text = "NIM: ${mhs.nim}"
            binding.tvJurusan.text = mhs.jurusan

            binding.btnEdit.setOnClickListener { onEditClick(mhs) }
            binding.btnDelete.setOnClickListener { onDeleteClick(mhs) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMahasiswaBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Mahasiswa>() {
            override fun areItemsTheSame(oldItem: Mahasiswa, newItem: Mahasiswa): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: Mahasiswa, newItem: Mahasiswa): Boolean {
                return oldItem == newItem
            }
        }
    }
}