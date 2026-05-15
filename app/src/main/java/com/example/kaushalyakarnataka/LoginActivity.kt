package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class LoginActivity : AppCompatActivity() {

    lateinit var etEmail: EditText

    lateinit var etPassword: EditText

    lateinit var btnLogin: Button

    lateinit var tvRegister: TextView

    lateinit var auth: FirebaseAuth

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        etEmail =
            findViewById(R.id.etEmail)

        etPassword =
            findViewById(R.id.etPassword)

        btnLogin =
            findViewById(R.id.btnLogin)

        tvRegister =
            findViewById(R.id.tvRegister)

        auth = FirebaseAuth.getInstance()

        db = FirebaseFirestore.getInstance()

        btnLogin.setOnClickListener {

            loginUser()
        }

        tvRegister.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    RegisterActivity::class.java
                )
            )
        }
    }

    private fun loginUser() {

        val email =
            etEmail.text.toString().trim()

        val password =
            etPassword.text.toString().trim()

        // Validation

        if (email.isEmpty()) {

            Toast.makeText(
                this,
                "Enter Email",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        if (password.isEmpty()) {

            Toast.makeText(
                this,
                "Enter Password",
                Toast.LENGTH_SHORT
            ).show()

            return
        }

        auth.signInWithEmailAndPassword(
            email,
            password
        )

            .addOnSuccessListener {

                val uid =
                    auth.currentUser!!.uid

                db.collection("users")
                    .document(uid)
                    .get()

                    .addOnSuccessListener {

                        val role =
                            it.getString("role")

                        // Worker Login

                        if (role == "Worker") {

                            startActivity(
                                Intent(
                                    this,
                                    WorkerDashboardActivity::class.java
                                )
                            )
                        }

                        // Customer Login

                        else {

                            startActivity(
                                Intent(
                                    this,
                                    HomeActivity::class.java
                                )
                            )
                        }

                        finish()
                    }
            }

            .addOnFailureListener {

                Toast.makeText(
                    this,
                    it.message,
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}