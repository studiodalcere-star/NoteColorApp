package com.notecolor.app

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class NoteRepository(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("notes_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val notesKey = "notes_list"

    fun getAllNotes(): MutableList<Note> {
        val json = prefs.getString(notesKey, null) ?: return mutableListOf()
        val type = object : TypeToken<MutableList<Note>>() {}.type
        return gson.fromJson(json, type)
    }

    fun saveNote(note: Note) {
        val notes = getAllNotes()
        val index = notes.indexOfFirst { it.id == note.id }
        
        if (index != -1) {
            notes[index] = note
        } else {
            notes.add(note)
        }
        
        saveAll(notes)
    }

    fun deleteNote(noteId: String) {
        val notes = getAllNotes()
        notes.removeAll { it.id == noteId }
        saveAll(notes)
    }

    fun getNoteById(noteId: String): Note? {
        return getAllNotes().find { it.id == noteId }
    }

    private fun saveAll(notes: List<Note>) {
        val json = gson.toJson(notes)
        prefs.edit().putString(notesKey, json).apply()
    }

    fun exportAllNotesToText(): String {
        val notes = getAllNotes()
        if (notes.isEmpty()) return "Nessuna nota da esportare."

        val separator = "─".repeat(40)
        val sb = StringBuilder()

        notes.forEach { note ->
            sb.append("$separator\n")
            sb.append("📝 ${note.title.ifEmpty { "(Senza titolo)" }}\n")
            sb.append("📅 ${formatTimestamp(note.timestamp)}\n")
            sb.append("$separator\n")
            sb.append("${note.body}\n\n")
        }

        sb.append("\n── Esportato da NoteColor il ${formatTimestamp(System.currentTimeMillis())} ──")
        return sb.toString()
    }

    fun exportSingleNoteToText(noteId: String): String {
        val note = getNoteById(noteId) ?: return "Nota non trovata."
        val separator = "─".repeat(40)
        
        return buildString {
            append("$separator\n")
            append("📝 ${note.title.ifEmpty { "(Senza titolo)" }}\n")
            append("📅 ${formatTimestamp(note.timestamp)}\n")
            append("$separator\n")
            append("${note.body}\n\n")
            append("\n── Esportato da NoteColor il ${formatTimestamp(System.currentTimeMillis())} ──")
        }
    }

    private fun formatTimestamp(timestamp: Long): String {
        val sdf = java.text.SimpleDateFormat("dd MMM yyyy, HH:mm", java.util.Locale.ITALIAN)
        return sdf.format(java.util.Date(timestamp))
    }
}
