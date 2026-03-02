package com.notecolor.app

import android.graphics.Color
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import com.google.android.material.chip.Chip
import com.google.android.material.chip.ChipGroup

class EditorActivity : AppCompatActivity() {

    private lateinit var titleEdit: EditText
    private lateinit var bodyEdit: EditText
    private lateinit var colorChipGroup: ChipGroup
    private lateinit var repository: NoteRepository

    private var noteId: String? = null
    private var currentNote: Note? = null
    private var selectedColor: Int = 0xFFFFD166.toInt()

    private val colorPalette = listOf(
        0xFFFFD166.toInt(), 0xFF06D6A0.toInt(), 0xFF118AB2.toInt(), 0xFFEF476F.toInt(),
        0xFFF4A261.toInt(), 0xFFA8DADC.toInt(), 0xFFB5E48C.toInt(), 0xFFF9C74F.toInt(),
        0xFFC77DFF.toInt(), 0xFFFF99C8.toInt(), 0xFFCAFFBF.toInt(), 0xFFFFD6A5.toInt(),
        0xFFE9C46A.toInt(), 0xFF2A9D8F.toInt(), 0xFFE76F51.toInt(), 0xFF264653.toInt()
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_editor)

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Nuova nota"

        repository = NoteRepository(this)

        titleEdit = findViewById(R.id.editTitle)
        bodyEdit = findViewById(R.id.editBody)
        colorChipGroup = findViewById(R.id.colorChipGroup)

        setupColorPicker()

        noteId = intent.getStringExtra("note_id")
        if (noteId != null) {
            loadNote(noteId!!)
            supportActionBar?.title = "Modifica nota"
        }

        // Auto-save on text change with debounce
        titleEdit.addTextChangedListener { 
            // Optional: implement auto-save here
        }
        bodyEdit.addTextChangedListener {
            // Optional: implement auto-save here
        }
    }

    private fun setupColorPicker() {
        colorPalette.forEach { color ->
            val chip = Chip(this).apply {
                chipBackgroundColor = android.content.res.ColorStateList.valueOf(color)
                isCheckable = true
                checkedIcon = getDrawable(R.drawable.ic_check)
                setOnClickListener {
                    selectedColor = color
                    updateUIForColor(color)
                }
                layoutParams = ChipGroup.LayoutParams(120, 120).apply {
                    setMargins(8, 8, 8, 8)
                }
            }
            colorChipGroup.addView(chip)
        }

        // Select first color by default
        (colorChipGroup.getChildAt(0) as? Chip)?.isChecked = true
    }

    private fun updateUIForColor(color: Int) {
        // Update background or accent based on selected color
        window.statusBarColor = adjustColorBrightness(color, 0.8f)
    }

    private fun adjustColorBrightness(color: Int, factor: Float): Int {
        val r = (Color.red(color) * factor).toInt().coerceIn(0, 255)
        val g = (Color.green(color) * factor).toInt().coerceIn(0, 255)
        val b = (Color.blue(color) * factor).toInt().coerceIn(0, 255)
        return Color.rgb(r, g, b)
    }

    private fun loadNote(id: String) {
        currentNote = repository.getNoteById(id)
        currentNote?.let { note ->
            titleEdit.setText(note.title)
            bodyEdit.setText(note.body)
            selectedColor = note.color

            // Select the corresponding color chip
            colorPalette.forEachIndexed { index, color ->
                if (color == note.color) {
                    (colorChipGroup.getChildAt(index) as? Chip)?.isChecked = true
                }
            }
            updateUIForColor(note.color)
        }
    }

    private fun saveNote() {
        val title = titleEdit.text.toString().trim()
        val body = bodyEdit.text.toString().trim()

        if (title.isEmpty() && body.isEmpty()) {
            Toast.makeText(this, "Scrivi qualcosa prima di salvare!", Toast.LENGTH_SHORT).show()
            return
        }

        val note = if (noteId != null) {
            currentNote?.apply {
                this.title = title
                this.body = body
                this.color = selectedColor
                this.timestamp = System.currentTimeMillis()
            } ?: Note(title = title, body = body, color = selectedColor)
        } else {
            Note(title = title, body = body, color = selectedColor)
        }

        repository.saveNote(note)
        Toast.makeText(this, "Nota salvata!", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun deleteNote() {
        if (noteId == null) {
            finish()
            return
        }

        AlertDialog.Builder(this)
            .setTitle("Elimina nota")
            .setMessage("Vuoi eliminare questa nota?")
            .setPositiveButton("Elimina") { _, _ ->
                repository.deleteNote(noteId!!)
                Toast.makeText(this, "Nota eliminata", Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton("Annulla", null)
            .show()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.editor_menu, menu)
        menu.findItem(R.id.action_delete)?.isVisible = (noteId != null)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressed()
                true
            }
            R.id.action_save -> {
                saveNote()
                true
            }
            R.id.action_delete -> {
                deleteNote()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onBackPressed() {
        // Optional: show unsaved changes dialog
        super.onBackPressed()
    }
}
