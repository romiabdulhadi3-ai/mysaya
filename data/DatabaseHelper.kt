package com.romi.mysaya.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.romi.mysaya.model.Mahasiswa

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "kampus.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "mahasiswa"

        private const val COL_ID = "id"
        private const val COL_NIM = "nim"
        private const val COL_NAMA = "nama"
        private const val COL_JURUSAN = "jurusan"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTable = """
            CREATE TABLE $TABLE_NAME (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NIM TEXT NOT NULL,
                $COL_NAMA TEXT NOT NULL,
                $COL_JURUSAN TEXT NOT NULL
            )
        """.trimIndent()
        db.execSQL(createTable)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    fun insertMahasiswa(mhs: Mahasiswa): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NIM, mhs.nim)
            put(COL_NAMA, mhs.nama)
            put(COL_JURUSAN, mhs.jurusan)
        }
        return db.insert(TABLE_NAME, null, values)
    }

    fun getAllMahasiswa(): List<Mahasiswa> {
        val list = mutableListOf<Mahasiswa>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM $TABLE_NAME ORDER BY $COL_ID DESC", null)

        cursor.use {
            if (it.moveToFirst()) {
                do {
                    val mhs = Mahasiswa(
                        id = it.getInt(it.getColumnIndexOrThrow(COL_ID)),
                        nim = it.getString(it.getColumnIndexOrThrow(COL_NIM)),
                        nama = it.getString(it.getColumnIndexOrThrow(COL_NAMA)),
                        jurusan = it.getString(it.getColumnIndexOrThrow(COL_JURUSAN))
                    )
                    list.add(mhs)
                } while (it.moveToNext())
            }
        }
        return list
    }

    fun updateMahasiswa(mhs: Mahasiswa): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COL_NIM, mhs.nim)
            put(COL_NAMA, mhs.nama)
            put(COL_JURUSAN, mhs.jurusan)
        }
        return db.update(TABLE_NAME, values, "$COL_ID = ?", arrayOf(mhs.id.toString()))
    }

    fun deleteMahasiswa(id: Int): Int {
        val db = writableDatabase
        return db.delete(TABLE_NAME, "$COL_ID = ?", arrayOf(id.toString()))
    }
}
