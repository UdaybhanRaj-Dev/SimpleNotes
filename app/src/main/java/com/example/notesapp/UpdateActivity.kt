package com.example.notesapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.notesapp.databinding.ActivityUpdateBinding

class UpdateActivity : AppCompatActivity() {
   private lateinit var binding: ActivityUpdateBinding
    private lateinit var db : NotesDatabaseHelper
    private var noteId:Int=-1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding= ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener( binding.main){ v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        db= NotesDatabaseHelper(this)
        noteId=intent.getIntExtra("note_id",-1)
        if (noteId==-1)
        {
            finish()
            return
        }

        val note=db.getNotByid(noteId)
        binding.Edittile.setText(note.title)
        binding.EditContent.setText(note.content)

        binding.Editsavebutton.setOnClickListener {

            val newTitle=binding.Edittile.text.toString()
            val newContent=binding.EditContent.text.toString()
            val updateNote=Note(noteId,newTitle,newContent)
            db.Updatenote(updateNote)
            finish()
            Toast.makeText(this,"Changes Saved ", Toast.LENGTH_SHORT).show()
        }
    }
}