package com.example.kaushalyakarnataka

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class SearchActivity : AppCompatActivity() {

    lateinit var etSearch: EditText

    lateinit var recyclerSearch: RecyclerView

    lateinit var workerList: ArrayList<Worker>

    lateinit var filteredList: ArrayList<Worker>

    lateinit var adapter: WorkerAdapter

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_search)

        etSearch = findViewById(R.id.etSearch)

        recyclerSearch =
            findViewById(R.id.recyclerSearch)

        recyclerSearch.layoutManager =
            LinearLayoutManager(this)

        workerList = ArrayList()

        filteredList = ArrayList()

        adapter = WorkerAdapter(filteredList)

        recyclerSearch.adapter = adapter

        db = FirebaseFirestore.getInstance()

        loadWorkers()

        etSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                filterWorkers(s.toString())
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })
    }

    private fun loadWorkers() {

        db.collection("workers")
            .get()

            .addOnSuccessListener {

                workerList.clear()

                for (document in it) {

                    val worker =
                        document.toObject(Worker::class.java)

                    workerList.add(worker)
                }

                filteredList.clear()

                filteredList.addAll(workerList)

                adapter.notifyDataSetChanged()
            }
    }

    private fun filterWorkers(query: String) {

        filteredList.clear()

        for (worker in workerList) {

            if (worker.category.lowercase()
                    .contains(query.lowercase())
            ) {

                filteredList.add(worker)
            }
        }

        adapter.notifyDataSetChanged()
    }
}