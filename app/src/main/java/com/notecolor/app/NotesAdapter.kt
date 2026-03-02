package com.notecolor.app

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import java.text.SimpleDateFormat
import java.util.*

class NotesAdapter(
    private var notes: List<Note>,
    private val onNoteClick: (Note) -> Unit,
    private val onNoteExport: (Note) -> Unit,
    private val onNoteDelete: (Note) -> Unit
) : RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    inner class NoteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cardView: MaterialCardView = view.findViewById(R.id.noteCard)
        val titleText: TextView = view.findViewById(R.id.noteTitle)
        val bodyText: TextView = view.findViewById(R.id.noteBody)
        val dateText: TextView = view.findViewById(R.id.noteDate)
        val exportBtn: View = view.findViewById(R.id.btnExport)
        val deleteBtn: View = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        
        holder.cardView.setCardBackgroundColor(note.color)
        
        if (note.title.isNotEmpty()) {
            holder.titleText.text = note.title
            holder.titleText.visibility = View.VISIBLE
        } else {
            holder.titleText.visibility = View.GONE
        }
        
        holder.bodyText.text = note.body
        holder.dateText.text = formatDate(note.timestamp)
        
        // Adjust text color based on background brightness
        val brightness = calculateBrightness(note.color)
        val textColor = if (brightness > 0.5f) Color.parseColor("#1A1A1A") else Color.parseColor("#F0F0F0")
        holder.titleText.setTextColor(textColor)
        holder.bodyText.setTextColor(adjustAlpha(textColor, 0.8f))
        holder.dateText.setTextColor(adjustAlpha(textColor, 0.6f))
        
        holder.cardView.setOnClickListener { onNoteClick(note) }
        holder.exportBtn.setOnClickListener { onNoteExport(note) }
        holder.deleteBtn.setOnClickListener { onNoteDelete(note) }
    }

    override fun getItemCount() = notes.size

    fun updateNotes(newNotes: List<Note>) {
        notes = newNotes
        notifyDataSetChanged()
    }

    private fun formatDate(timestamp: Long): String {
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.ITALIAN)
        return sdf.format(Date(timestamp))
    }

    private fun calculateBrightness(color: Int): Float {
        val red = Color.red(color) / 255f
        val green = Color.green(color) / 255f
        val blue = Color.blue(color) / 255f
        return (red * 0.299f + green * 0.587f + blue * 0.114f)
    }

    private fun adjustAlpha(color: Int, alpha: Float): Int {
        val a = (Color.alpha(color) * alpha).toInt()
        val r = Color.red(color)
        val g = Color.green(color)
        val b = Color.blue(color)
        return Color.argb(a, r, g, b)
    }
}
