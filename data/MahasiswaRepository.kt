package com.romi.mysaya.data

import com.romi.mysaya.model.Mahasiswa

class MahasiswaRepository(private val dbHelper: DatabaseHelper) {
    fun getAll(): List<Mahasiswa> = dbHelper.getAllMahasiswa()
    fun insert(mahasiswa: Mahasiswa): Long = dbHelper.insertMahasiswa(mahasiswa)
    fun update(mahasiswa: Mahasiswa): Int = dbHelper.updateMahasiswa(mahasiswa)
    fun delete(id: Int): Int = dbHelper.deleteMahasiswa(id)
}
