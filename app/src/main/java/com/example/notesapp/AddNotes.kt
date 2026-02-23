package com.example.notesapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.notesapp.databinding.ActivityaddnotesBinding

class AddNotes : AppCompatActivity() {
    lateinit var bindings : ActivityaddnotesBinding
    lateinit var db: NotesDatabaseHelper
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        bindings= ActivityaddnotesBinding.inflate(layoutInflater)
        setContentView(bindings.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db= NotesDatabaseHelper(this)
        bindings.savebutton.setOnClickListener {
             val title=bindings.edittexttitle.text.toString()
            val content=bindings.edittextcantent.text.toString()
            val note= Note(0,title,content)
            db.insertdata(note)
            finish()
            Toast.makeText(this,"Note saved ", Toast.LENGTH_SHORT).show()


        }



    }
}