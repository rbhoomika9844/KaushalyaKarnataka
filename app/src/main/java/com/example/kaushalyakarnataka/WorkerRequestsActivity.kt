package com.example.kaushalyakarnataka

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class WorkerRequestsActivity : AppCompatActivity() {

    lateinit var recyclerRequests: RecyclerView

    lateinit var requestList: ArrayList<Booking>

    lateinit var adapter: RequestAdapter

    lateinit var db: FirebaseFirestore

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_worker_requests
        )

        recyclerRequests =
            findViewById(R.id.recyclerRequests)

        recyclerRequests.layoutManager =
            LinearLayoutManager(this)

        requestList = ArrayList()

        adapter =
            RequestAdapter(requestList)

        recyclerRequests.adapter = adapter

        db = FirebaseFirestore.getInstance()

        auth = FirebaseAuth.getInstance()

        loadRequests()
    }

    private fun loadRequests() {

        val workerId =
            auth.currentUser?.uid

        db.collection("bookings")

            .whereEqualTo(
                "workerId",
                workerId
            )

            .get()

            .addOnSuccessListener {

                requestList.clear()

                for (document in it) {

                    val booking =
                        document.toObject(
                            Booking::class.java
                        )

                    requestList.add(booking)
                }

                adapter.notifyDataSetChanged()
            }
    }
}