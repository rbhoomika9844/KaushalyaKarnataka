package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ProfileActivity : AppCompatActivity() {

    lateinit var tvProfileUser: TextView

    lateinit var tvProfileEmail: TextView

    lateinit var tvBookingsCount: TextView

    lateinit var tvReviewsCount: TextView

    lateinit var btnEditProfile: Button

    lateinit var btnLogout: Button

    lateinit var auth: FirebaseAuth

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_profile)

        tvProfileUser =
            findViewById(R.id.tvProfileUser)

        tvProfileEmail =
            findViewById(R.id.tvProfileEmail)

        tvBookingsCount =
            findViewById(R.id.tvBookingsCount)

        tvReviewsCount =
            findViewById(R.id.tvReviewsCount)

        btnEditProfile =
            findViewById(R.id.btnEditProfile)

        btnLogout =
            findViewById(R.id.btnLogout)

        auth = FirebaseAuth.getInstance()

        db = FirebaseFirestore.getInstance()

        loadProfile()

        btnEditProfile.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    EditProfileActivity::class.java
                )
            )
        }

        btnLogout.setOnClickListener {

            auth.signOut()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }

    private fun loadProfile() {

        val uid = auth.currentUser?.uid

        if (uid != null) {

            db.collection("workers")
                .document(uid)
                .get()

                .addOnSuccessListener {

                    tvProfileUser.text =
                        it.getString("name")

                    tvProfileEmail.text =
                        auth.currentUser?.email

                    tvBookingsCount.text =
                        "12"

                    tvReviewsCount.text =
                        "48"
                }
        }
    }

    override fun onResume() {
        super.onResume()

        loadProfile()
    }
}