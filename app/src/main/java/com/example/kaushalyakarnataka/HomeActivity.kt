package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.firebase.firestore.FirebaseFirestore

class HomeActivity : AppCompatActivity() {

    lateinit var recyclerWorkers: RecyclerView

    lateinit var workerList: ArrayList<Worker>

    lateinit var adapter: WorkerAdapter

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        recyclerWorkers =
            findViewById(R.id.recyclerWorkers)

        recyclerWorkers.layoutManager =
            LinearLayoutManager(this)

        workerList = ArrayList()

        adapter = WorkerAdapter(workerList)

        recyclerWorkers.adapter = adapter

        db = FirebaseFirestore.getInstance()

        loadWorkers()

        val bottomNavigation =
            findViewById<BottomNavigationView>(
                R.id.bottomNavigation
            )

        bottomNavigation.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {

                    true
                }

                R.id.nav_search -> {

                    startActivity(
                        Intent(
                            this,
                            SearchActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_bookings -> {

                    startActivity(
                        Intent(
                            this,
                            BookingsActivity::class.java
                        )
                    )

                    true
                }

                R.id.nav_profile -> {

                    startActivity(
                        Intent(
                            this,
                            ProfileActivity::class.java
                        )
                    )

                    true
                }

                else -> false
            }
        }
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

                adapter.notifyDataSetChanged()
            }
    }
}