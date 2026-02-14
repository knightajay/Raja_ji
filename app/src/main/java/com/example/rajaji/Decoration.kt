package com.example.rajaji

import android.os.Bundle
import android.util.Log
import android.widget.ImageButton
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.rajaji.Adapter.DecorationAdapter
import com.example.rajaji.model.decorationdata
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import java.util.Locale

class Decoration : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var searchView: SearchView
    private lateinit var backbutton: ImageButton
    private var nList = ArrayList<decorationdata>()
    private lateinit var adapter: DecorationAdapter
    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_decoration)

        recyclerView = findViewById(R.id.recyclerView)
        searchView = findViewById(R.id.searchView)
        backbutton = findViewById(R.id.backbutton)
        
        recyclerView.setHasFixedSize(true)
        recyclerView.layoutManager = LinearLayoutManager(this)
        
        backbutton.setOnClickListener {
            finish()
        }

        retrivedata()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterList(newText)
                return true
            }
        })
    }

    private fun filterList(query: String?) {
        if (!::adapter.isInitialized) return

        val filteredList = ArrayList<decorationdata>()
        if (!query.isNullOrBlank()) {
            val lowerCaseQuery = query.lowercase(Locale.ROOT)
            for (i in nList) {
                if (i.companyname.lowercase(Locale.ROOT).contains(lowerCaseQuery) ||
                    i.companyAdress.lowercase(Locale.ROOT).contains(lowerCaseQuery) ||
                    i.rating.lowercase(Locale.ROOT).contains(lowerCaseQuery)
                ) {
                    filteredList.add(i)
                }
            }
            if (filteredList.isEmpty()) {
                Toast.makeText(this, "No data found", Toast.LENGTH_SHORT).show()
            }
            adapter.setFilteredList(filteredList)
        } else {
            adapter.setFilteredList(nList)
        }
    }

    private fun retrivedata() {
        database = FirebaseDatabase.getInstance()
        val menuRef = database.reference.child("Decoration")
        menuRef.addListenerForSingleValueEvent(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                nList.clear()
                for (Snapshot in snapshot.children) {
                    val carpetd = Snapshot.getValue(decorationdata::class.java)
                    if (carpetd != null) {
                        nList.add(carpetd)
                    }
                }
                setAdapter()
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("FirebaseData", "Error: ${error.message}")
            }
        })
    }

    private fun setAdapter() {
        adapter = DecorationAdapter(nList, this)
        recyclerView.adapter = adapter
    }
}
