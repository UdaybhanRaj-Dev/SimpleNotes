package com.example.notesapp

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.ContactsContract

class NotesDatabaseHelper(context: Context ): SQLiteOpenHelper(context,DATABASE_NAME,null,DATABASE_VERSION) {
    override fun onCreate(db: SQLiteDatabase?) {
        val createTablequery =
            "CREATE TABLE $TABLE_NAME($COLUMN_ID INTEGER PRIMARY KEY,$COLUMN_TITLE TEXT ,$COLUMN_CONTENT TEXT)"
        db?.execSQL(createTablequery)
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        val dropTableQuery = "DROP TABLE IF EXISTS $TABLE_NAME"
        db?.execSQL(dropTableQuery)
        onCreate(db)

    }


    companion object {
        private const val DATABASE_NAME = "NotesApp.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "allnotes"
        private const val COLUMN_ID = "id"
        private const val COLUMN_TITLE = "title"
        private const val COLUMN_CONTENT = "content"


    }

    fun insertdata(note: Note) {
        val db = writableDatabase
        val value = ContentValues().apply {

            put(COLUMN_TITLE, note.title)
            put(COLUMN_CONTENT, note.content)

        }
        db.insert(TABLE_NAME, null, value)
        db.close()

    }

    fun getALldata(): MutableList<Note> {
        val noteList = mutableListOf<Note>()
        val db = readableDatabase
        val query = "SELECT * FROM $TABLE_NAME"
        val cursor = db.rawQuery(query, null)
        while (cursor.moveToNext()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID))
            val title=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
            val content=cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CONTENT))
            val note=Note(id,title,content)
            noteList.add(note)
        }
        cursor.close()
        db.close()
        return noteList

    }

    fun Updatenote(note:Note)
    {
        val db =writableDatabase
        val values= ContentValues().apply {

            put(COLUMN_TITLE,note.title)
            put(COLUMN_CONTENT,note.content)

        }
        val whereClause="$COLUMN_ID = ?"
        val whereArgs=arrayOf(note.id.toString())
        db.update(TABLE_NAME,values,whereClause,whereArgs)
        db.close()

    }

    fun getNotByid(noteId:Int):Note
    {
       val db =readableDatabase
        val query= "SELECT *  FROM $TABLE_NAME WHERE $COLUMN_ID=$noteId"
        val Cursor=db.rawQuery(query,null)
        Cursor.moveToFirst()

        val id=Cursor.getInt(Cursor.getColumnIndexOrThrow(COLUMN_ID))
        val title=Cursor.getString(Cursor.getColumnIndexOrThrow(COLUMN_TITLE))
        val content=Cursor.getString(Cursor.getColumnIndexOrThrow(COLUMN_CONTENT))
        Cursor.close()
        db.close()
        return Note(id,title,content)
    }


    fun daleteNote(noteId:Int)
    {

        val db=readableDatabase
        val whereClause="$COLUMN_ID=?"
        val whereArgs=arrayOf(noteId.toString())
        db.delete(TABLE_NAME,whereClause,whereArgs)
        db.close()
    }




}

