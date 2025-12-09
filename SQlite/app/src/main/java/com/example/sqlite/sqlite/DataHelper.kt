package com.example.sqlite.sqlite
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.widget.Toast
import com.example.sqlite.Student
class DataHelper(private val context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "mabase2.db"
        private const val DATABASE_VERSION = 1
        const val TABLE_NAME = "STUDENT"
        const val KEY_NCE = "NCE"
        const val KEY_PRENOM = "PRENOM"
        const val KEY_GENRE = "GENRE"
        const val KEY_MAIL = "MAIL"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val CREATE_TABLE = ("CREATE TABLE $TABLE_NAME ("
                + "$KEY_NCE TEXT PRIMARY KEY,"
                + "$KEY_PRENOM TEXT,"
                + "$KEY_GENRE TEXT,"
                + "$KEY_MAIL TEXT)"
                )
        db.execSQL(CREATE_TABLE)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    // ---------------------------
    //  INSERT
    // ---------------------------
    fun addStudent(student: Student): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()

        values.put(KEY_NCE, student.nce)
        values.put(KEY_PRENOM, student.prenom)
        values.put(KEY_GENRE, student.genre)
        values.put(KEY_MAIL, student.mail)

        val success = db.insert(TABLE_NAME, null, values)
        db.close()

        return if (success == -1L) {
            Toast.makeText(context, "Échec d'insertion", Toast.LENGTH_SHORT).show()
            false
        } else {
            Toast.makeText(context, "Étudiant ajouté avec succès", Toast.LENGTH_SHORT).show()
            true
        }
    }

    // ---------------------------
    // READ ALL
    // ---------------------------
    fun getAllStudent(): ArrayList<Student> {
        val list = ArrayList<Student>()
        val db = this.readableDatabase
        val query = "SELECT * FROM $TABLE_NAME"
        val cursor = db.rawQuery(query, null)

        if (cursor.moveToFirst()) {
            do {
                val s = Student(
                    nce = cursor.getString(0),
                    prenom = cursor.getString(1),
                    genre = cursor.getString(2),
                    mail = cursor.getString(3)
                )
                list.add(s)
            } while (cursor.moveToNext())
        }
        cursor.close()
        return list
    }

    // ---------------------------
    // DELETE
    // ---------------------------
    fun deleteStudent(nce: String): Boolean {
        val db = this.writableDatabase
        val success = db.delete(TABLE_NAME, "$KEY_NCE = ?", arrayOf(nce))
        db.close()
        return success > 0
    }

    // ---------------------------
    // UPDATE
    // ---------------------------
    fun updateStudent(student: Student): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()

        values.put(KEY_PRENOM, student.prenom)
        values.put(KEY_GENRE, student.genre)
        values.put(KEY_MAIL, student.mail)

        val success = db.update(
            TABLE_NAME,
            values,
            "$KEY_NCE = ?",
            arrayOf(student.nce)
        )
        db.close()
        return success > 0
    }
}
