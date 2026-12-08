package com.romi.mysaya

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.romi.mysaya.databinding.ActivityMainBinding
import com.romi.mysaya.databinding.DialogFormMahasiswaBinding
import com.romi.mysaya.model.Mahasiswa
import com.romi.mysaya.viewmodel.MahasiswaViewModel
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MahasiswaViewModel by viewModels()
    private lateinit var adapter: MahasiswaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        observeData()

        binding.fabAdd.setOnClickListener {
            showFormBottomSheet(null)
        }
    }

    private fun setupRecyclerView() {
        adapter = MahasiswaAdapter(
            onEditClick = { mahasiswa -> showFormBottomSheet(mahasiswa) },
            onDeleteClick = { mahasiswa -> showDeleteConfirmation(mahasiswa) }
        )
        binding.rvMahasiswa.layoutManager = LinearLayoutManager(this)
        binding.rvMahasiswa.adapter = adapter
    }

    private fun observeData() {
        viewModel.mahasiswaList.observe(this) { list ->
            adapter.submitList(list)
            binding.layoutEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun showFormBottomSheet(mahasiswa: Mahasiswa?) {
        val dialog = BottomSheetDialog(this)
        val formBinding = DialogFormMahasiswaBinding.inflate(layoutInflater)
        dialog.setContentView(formBinding.root)

        val isEdit = mahasiswa != null
        if (isEdit) {
            formBinding.tvDialogTitle.text = "Edit Data Mahasiswa"
            formBinding.btnSimpan.text = "Perbarui Data"
            formBinding.etNim.setText(mahasiswa?.nim)
            formBinding.etNama.setText(mahasiswa?.nama)
            formBinding.etJurusan.setText(mahasiswa?.jurusan)
        }

        formBinding.btnSimpan.setOnClickListener {
            val nim = formBinding.etNim.text.toString().trim()
            val nama = formBinding.etNama.text.toString().trim()
            val jurusan = formBinding.etJurusan.text.toString().trim()

            if (nim.isEmpty() || nama.isEmpty() || jurusan.isEmpty()) {
                Toast.makeText(this, "Semua kolom wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (isEdit && mahasiswa != null) {
                viewModel.updateMahasiswa(mahasiswa.copy(nim = nim, nama = nama, jurusan = jurusan))
                Toast.makeText(this, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.addMahasiswa(nim, nama, jurusan)
                Toast.makeText(this, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun showDeleteConfirmation(mahasiswa: Mahasiswa) {
        MaterialAlertDialogBuilder(this)
            .setTitle("Hapus Data")
            .setMessage("Yakin ingin menghapus data ${mahasiswa.nama}?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewModel.deleteMahasiswa(mahasiswa.id)
                Toast.makeText(this, "Data dihapus", Toast.LENGTH_SHORT).show()
            }
            .show()
    }
}
