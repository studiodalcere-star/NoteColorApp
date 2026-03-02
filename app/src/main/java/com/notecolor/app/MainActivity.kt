package com.notecolor.app

import android.content.Intent
import android.os.Bundle
import android.os.Environment
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.google.android.material.floatingactionbutton.FloatingActionButton
import androidx.recyclerview.widget.RecyclerView
import java.io.File
import java.io.FileWriter

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NotesAdapter
    private lateinit var repository: NoteRepository
    private lateinit var fab: FloatingActionButton
    private lateinit var emptyView: View

    private var allNotes = mutableListOf<Note>()
    private var filteredNotes = mutableListOf<Note>()
    private var isGridLayout = true
    private var currentSort = SortType.NEWEST

    enum class SortType {
        NEWEST, OLDEST, A_Z, COLOR
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.title = "NoteColor"

        repository = NoteRepository(this)
        
        recyclerView = findViewById(R.id.recyclerView)
        fab = findViewById(R.id.fab)
        emptyView = findViewById(R.id.emptyView)

        setupRecyclerView()
        loadNotes()

        fab.setOnClickListener {
            startActivity(Intent(this, EditorActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadNotes()
    }

    private fun setupRecyclerView() {
        adapter = NotesAdapter(
            notes = filteredNotes,
            onNoteClick = { note ->
                val intent = Intent(this, EditorActivity::class.java)
                intent.putExtra("note_id", note.id)
                startActivity(intent)
            },
            onNoteExport = { note ->
                exportSingleNote(note)
            },
            onNoteDelete = { note ->
                showDeleteConfirmation(note)
            }
        )

        recyclerView.adapter = adapter
        updateLayoutManager()
    }

    private fun updateLayoutManager() {
        recyclerView.layoutManager = if (isGridLayout) {
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        } else {
            LinearLayoutManager(this)
        }
    }

    private fun loadNotes() {
        allNotes = repository.getAllNotes()
        applySortAndFilter()
        updateEmptyState()
    }

    private fun applySortAndFilter() {
        filteredNotes = allNotes.toMutableList()

        // Apply sorting
        when (currentSort) {
            SortType.NEWEST -> filteredNotes.sortByDescending { it.timestamp }
            SortType.OLDEST -> filteredNotes.sortBy { it.timestamp }
            SortType.A_Z -> filteredNotes.sortBy { it.title.lowercase() }
            SortType.COLOR -> filteredNotes.sortBy { it.color }
        }

        adapter.updateNotes(filteredNotes)
    }

    private fun filterNotes(query: String) {
        filteredNotes = if (query.isEmpty()) {
            allNotes.toMutableList()
        } else {
            allNotes.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.body.contains(query, ignoreCase = true)
            }.toMutableList()
        }

        // Reapply sorting
        when (currentSort) {
            SortType.NEWEST -> filteredNotes.sortByDescending { it.timestamp }
            SortType.OLDEST -> filteredNotes.sortBy { it.timestamp }
            SortType.A_Z -> filteredNotes.sortBy { it.title.lowercase() }
            SortType.COLOR -> filteredNotes.sortBy { it.color }
        }

        adapter.updateNotes(filteredNotes)
        updateEmptyState()
    }

    private fun updateEmptyState() {
        if (filteredNotes.isEmpty()) {
            emptyView.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyView.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    private fun showDeleteConfirmation(note: Note) {
        AlertDialog.Builder(this)
            .setTitle("Elimina nota")
            .setMessage("Vuoi eliminare questa nota?")
            .setPositiveButton("Elimina") { _, _ ->
                repository.deleteNote(note.id)
                loadNotes()
                Toast.makeText(this, "Nota eliminata", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Annulla", null)
            .show()
    }

    private fun exportSingleNote(note: Note) {
        val text = repository.exportSingleNoteToText(note.id)
        shareOrSaveText(text, "nota_${note.id}.txt")
    }

    private fun exportAllNotes() {
        if (allNotes.isEmpty()) {
            Toast.makeText(this, "Nessuna nota da esportare", Toast.LENGTH_SHORT).show()
            return
        }

        val text = repository.exportAllNotesToText()
        shareOrSaveText(text, "note_export_${System.currentTimeMillis()}.txt")
    }

    private fun shareOrSaveText(text: String, filename: String) {
        try {
            val file = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), filename)
            FileWriter(file).use { it.write(text) }

            val uri = FileProvider.getUriForFile(
                this,
                "${applicationContext.packageName}.fileprovider",
                file
            )

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_STREAM, uri)
                putExtra(Intent.EXTRA_TEXT, text)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }

            startActivity(Intent.createChooser(shareIntent, "Esporta nota"))
            Toast.makeText(this, "File salvato in: ${file.absolutePath}", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Errore esportazione: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)

        val searchItem = menu.findItem(R.id.action_search)
        val searchView = searchItem.actionView as SearchView
        searchView.queryHint = "Cerca nelle note..."

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterNotes(newText ?: "")
                return true
            }
        })

        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_export_all -> {
                exportAllNotes()
                true
            }
            R.id.action_layout -> {
                isGridLayout = !isGridLayout
                updateLayoutManager()
                Toast.makeText(this, if (isGridLayout) "Griglia" else "Lista", Toast.LENGTH_SHORT).show()
                true
            }
            R.id.action_sort_newest -> {
                currentSort = SortType.NEWEST
                applySortAndFilter()
                true
            }
            R.id.action_sort_oldest -> {
                currentSort = SortType.OLDEST
                applySortAndFilter()
                true
            }
            R.id.action_sort_az -> {
                currentSort = SortType.A_Z
                applySortAndFilter()
                true
            }
            R.id.action_sort_color -> {
                currentSort = SortType.COLOR
                applySortAndFilter()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
