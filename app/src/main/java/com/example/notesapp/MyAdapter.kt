package com.example.notesapp

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MyAdapter (private var NoteList: MutableList<Note>,private val context: Activity) :
    RecyclerView.Adapter<MyAdapter.NoteViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NoteViewHolder {
         val view= LayoutInflater.from(parent.context).inflate(R.layout.note_item,parent,false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: NoteViewHolder,
        position: Int
    ) {
        val note=NoteList[position]

        holder.titletextview.text=note.title
        holder.contenttextview.text=note.content
        holder.updatebutton.setOnClickListener {
            val intent= Intent(holder.itemView.context, UpdateActivity::class.java).apply {
                putExtra("note_id",note.id)
            }
            holder.itemView.context.startActivity(intent)
        }

        holder.deletebutton.setOnClickListener {
            db.daleteNote(note.id)
            refreshData(db.getALldata())
            Toast.makeText(holder.itemView.context,"Delete Successfull",Toast.LENGTH_SHORT).show()
        }
}

    override fun getItemCount(): Int {
        return NoteList.size
    }

    private  val db: NotesDatabaseHelper= NotesDatabaseHelper(context)
    class NoteViewHolder(itemview: View): RecyclerView.ViewHolder(itemview)
    {
        val titletextview: TextView=itemview.findViewById(R.id.textviewTitle)
        val contenttextview: TextView=itemview.findViewById(R.id.textviewContent)
        val updatebutton: ImageView=itemview.findViewById(R.id.update)
        val deletebutton: ImageView=itemview.findViewById(R.id.delete)

    }

    fun refreshData (newNotes:MutableList<Note>)
    {
        NoteList.clear()
        NoteList.addAll(newNotes)
        notifyDataSetChanged()
    }


}