package com.example.kaushalyakarnataka

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class BookingsActivity : AppCompatActivity() {

    lateinit var listViewBookings: ListView

    lateinit var bookingList: ArrayList<String>

    lateinit var adapter: ArrayAdapter<String>

    lateinit var db: FirebaseFirestore

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_bookings)

        listViewBookings =
            findViewById(R.id.listViewBookings)

        bookingList = ArrayList()

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            bookingList
        )

        listViewBookings.adapter = adapter

        db = FirebaseFirestore.getInstance()

        auth = FirebaseAuth.getInstance()

        loadBookings()
    }

    private fun loadBookings() {

        val customerId =
            auth.currentUser?.uid

        db.collection("bookings")

            .whereEqualTo(
                "customerId",
                customerId
            )

            .get()

            .addOnSuccessListener {

                bookingList.clear()

                for (document in it) {

                    val booking =
                        document.toObject(
                            Booking::class.java
                        )

                    bookingList.add(

                        "Worker: ${booking.workerName}\n\n" +

                                "Category: ${booking.workerCategory}\n\n" +

                                "Date: ${booking.date}\n\n" +

                                "Time: ${booking.time}\n\n" +

                                "Status: ${booking.status}"
                    )
                }

                adapter.notifyDataSetChanged()
            }
    }
}