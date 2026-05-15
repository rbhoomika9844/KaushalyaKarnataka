package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class BookingActivity : AppCompatActivity() {

    lateinit var etDate: EditText

    lateinit var etTime: EditText

    lateinit var etAddress: EditText

    lateinit var btnConfirmBooking: Button

    lateinit var db: FirebaseFirestore

    lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_booking)

        etDate =
            findViewById(R.id.etDate)

        etTime =
            findViewById(R.id.etTime)

        etAddress =
            findViewById(R.id.etAddress)

        btnConfirmBooking =
            findViewById(R.id.btnConfirmBooking)

        db = FirebaseFirestore.getInstance()

        auth = FirebaseAuth.getInstance()

        btnConfirmBooking.setOnClickListener {

            saveBooking()
        }
    }

    private fun saveBooking() {

        val workerName =
            intent.getStringExtra("name") ?: ""

        val workerCategory =
            intent.getStringExtra("category") ?: ""

        val workerId =
            intent.getStringExtra("workerId") ?: ""

        val customerId =
            auth.currentUser?.uid ?: ""

        val bookingId =
            db.collection("bookings")
                .document().id

        val booking = Booking(

            bookingId,

            customerId,

            workerId,

            workerName,

            workerCategory,

            etDate.text.toString(),

            etTime.text.toString(),

            etAddress.text.toString(),

            "Pending"
        )

        db.collection("bookings")
            .document(bookingId)
            .set(booking)

            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Booking Request Sent",
                    Toast.LENGTH_LONG
                ).show()

                startActivity(
                    Intent(
                        this,
                        HomeActivity::class.java
                    )
                )

                finish()
            }
    }
}