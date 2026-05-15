package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : AppCompatActivity() {

    lateinit var etName: EditText

    lateinit var etCategory: EditText

    lateinit var etLocation: EditText

    lateinit var etExperience: EditText

    lateinit var etAbout: EditText

    lateinit var etPrice: EditText

    lateinit var etRegisterEmail: EditText

    lateinit var etRegisterPassword: EditText

    lateinit var rbCustomer: RadioButton

    lateinit var rbWorker: RadioButton

    lateinit var btnCreateAccount: Button

    lateinit var auth: FirebaseAuth

    lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_register)

        etName =
            findViewById(R.id.etName)

        etCategory =
            findViewById(R.id.etCategory)

        etLocation =
            findViewById(R.id.etLocation)

        etExperience =
            findViewById(R.id.etExperience)

        etAbout =
            findViewById(R.id.etAbout)

        etPrice =
            findViewById(R.id.etPrice)

        etRegisterEmail =
            findViewById(R.id.etRegisterEmail)

        etRegisterPassword =
            findViewById(R.id.etRegisterPassword)

        rbCustomer =
            findViewById(R.id.rbCustomer)

        rbWorker =
            findViewById(R.id.rbWorker)

        btnCreateAccount =
            findViewById(R.id.btnCreateAccount)

        auth = FirebaseAuth.getInstance()

        db = FirebaseFirestore.getInstance()

        rbWorker.setOnClickListener {

            showWorkerFields()
        }

        rbCustomer.setOnClickListener {

            hideWorkerFields()
        }

        btnCreateAccount.setOnClickListener {

            registerUser()
        }
    }

    private fun showWorkerFields() {

        etName.visibility = View.VISIBLE

        etCategory.visibility = View.VISIBLE

        etLocation.visibility = View.VISIBLE

        etExperience.visibility = View.VISIBLE

        etAbout.visibility = View.VISIBLE

        etPrice.visibility = View.VISIBLE
    }

    private fun hideWorkerFields() {

        etName.visibility = View.GONE

        etCategory.visibility = View.GONE

        etLocation.visibility = View.GONE

        etExperience.visibility = View.GONE

        etAbout.visibility = View.GONE

        etPrice.visibility = View.GONE
    }

    private fun registerUser() {

        val email =
            etRegisterEmail.text.toString().trim()

        val password =
            etRegisterPassword.text.toString().trim()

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

        var role = "Customer"

        if (rbWorker.isChecked) {

            role = "Worker"

            // Worker field validation

            if (etName.text.toString().trim().isEmpty()) {

                etName.error = "Enter Name"

                return
            }

            if (etCategory.text.toString().trim().isEmpty()) {

                etCategory.error = "Enter Category"

                return
            }

            if (etLocation.text.toString().trim().isEmpty()) {

                etLocation.error = "Enter Location"

                return
            }
        }

        auth.createUserWithEmailAndPassword(
            email,
            password
        )

            .addOnSuccessListener {

                val uid =
                    auth.currentUser!!.uid

                val user = hashMapOf(

                    "uid" to uid,

                    "email" to email,

                    "role" to role
                )

                db.collection("users")
                    .document(uid)
                    .set(user)

                // Worker Details

                if (role == "Worker") {

                    val worker = hashMapOf(

                        "uid" to uid,

                        "name" to
                                etName.text.toString(),

                        "category" to
                                etCategory.text.toString(),

                        "location" to
                                etLocation.text.toString(),

                        "experience" to
                                etExperience.text.toString(),

                        "about" to
                                etAbout.text.toString(),

                        "price" to
                                etPrice.text.toString(),

                        "rating" to "4.8"
                    )

                    db.collection("workers")
                        .document(uid)
                        .set(worker)
                }

                Toast.makeText(
                    this,
                    "Account Created Successfully",
                    Toast.LENGTH_LONG
                ).show()

                startActivity(
                    Intent(
                        this,
                        LoginActivity::class.java
                    )
                )

                finish()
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