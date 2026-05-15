package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class WorkerDashboardActivity : AppCompatActivity() {

    lateinit var tvWorkerGreeting: TextView

    lateinit var tvEarnings: TextView

    lateinit var tvBookings: TextView

    lateinit var tvRating: TextView

    lateinit var btnViewRequests: Button

    lateinit var btnManagePortfolio: Button

    lateinit var btnEditWorkerProfile: Button

    lateinit var auth: FirebaseAuth

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_worker_dashboard
        )

        tvWorkerGreeting =
            findViewById(R.id.tvWorkerGreeting)

        tvEarnings =
            findViewById(R.id.tvEarnings)

        tvBookings =
            findViewById(R.id.tvBookings)

        tvRating =
            findViewById(R.id.tvRating)

        btnViewRequests =
            findViewById(R.id.btnViewRequests)

        btnManagePortfolio =
            findViewById(R.id.btnManagePortfolio)

        btnEditWorkerProfile =
            findViewById(R.id.btnEditWorkerProfile)

        auth = FirebaseAuth.getInstance()

        db = FirebaseFirestore.getInstance()

        loadWorkerData()

        // Open Requests

        btnManagePortfolio.setOnClickListener {

            startActivity(

                Intent(
                    this,
                    PortfolioActivity::class.java
                )
            )
        }

        btnViewRequests.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    WorkerRequestsActivity::class.java
                )
            )
        }

        // Edit Profile

        btnEditWorkerProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EditProfileActivity::class.java
                )
            )
        }
    }

    private fun loadWorkerData() {

        val uid = auth.currentUser?.uid

        if (uid != null) {

            db.collection("workers")
                .document(uid)
                .get()

                .addOnSuccessListener {

                    val name =
                        it.getString("name")

                    val rating =
                        it.getString("rating")

                    tvWorkerGreeting.text =
                        "Hello $name 👋"

                    tvRating.text =
                        rating
                }
        }

        // Temporary Static Values

        tvEarnings.text = "₹12,500"

        tvBookings.text = "24"
    }
}