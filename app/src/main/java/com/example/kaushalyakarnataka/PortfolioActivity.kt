package com.example.kaushalyakarnataka

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import java.util.UUID

class PortfolioActivity : AppCompatActivity() {

    lateinit var btnUploadPortfolio: Button

    lateinit var recyclerPortfolio:
            RecyclerView

    lateinit var imageList:
            ArrayList<PortfolioImage>

    lateinit var adapter:
            PortfolioAdapter

    lateinit var db:
            FirebaseFirestore

    lateinit var storage:
            FirebaseStorage

    lateinit var auth:
            FirebaseAuth

    var imageUri: Uri? = null

    // Modern Image Picker

    private val imagePickerLauncher =

        registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->

            if (uri != null) {

                imageUri = uri

                uploadPortfolioImage()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_portfolio
        )

        btnUploadPortfolio =
            findViewById(
                R.id.btnUploadPortfolio
            )

        recyclerPortfolio =
            findViewById(
                R.id.recyclerPortfolio
            )

        recyclerPortfolio.layoutManager =
            LinearLayoutManager(this)

        imageList = ArrayList()

        adapter =
            PortfolioAdapter(imageList)

        recyclerPortfolio.adapter =
            adapter

        db = FirebaseFirestore.getInstance()

        storage =
            FirebaseStorage.getInstance()

        auth = FirebaseAuth.getInstance()

        loadPortfolioImages()

        btnUploadPortfolio
            .setOnClickListener {

                chooseImage()
            }
    }

    private fun chooseImage() {

        imagePickerLauncher.launch(
            "image/*"
        )
    }

    private fun uploadPortfolioImage() {

        val uid =
            auth.currentUser?.uid ?: return

        if (imageUri != null) {

            val fileName =
                UUID.randomUUID().toString()

            val ref = storage.reference

                .child(
                    "portfolioImages/$uid/$fileName.jpg"
                )

            ref.putFile(imageUri!!)

                .addOnSuccessListener {

                    ref.downloadUrl
                        .addOnSuccessListener {

                            savePortfolioImage(
                                it.toString()
                            )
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

    private fun savePortfolioImage(
        imageUrl: String
    ) {

        val uid =
            auth.currentUser?.uid ?: return

        val image =
            PortfolioImage(imageUrl)

        db.collection("workers")
            .document(uid)

            .collection("portfolio")

            .add(image)

            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Portfolio Image Uploaded",
                    Toast.LENGTH_SHORT
                ).show()

                loadPortfolioImages()
            }
    }

    private fun loadPortfolioImages() {

        val uid =
            auth.currentUser?.uid ?: return

        db.collection("workers")
            .document(uid)

            .collection("portfolio")

            .get()

            .addOnSuccessListener {

                imageList.clear()

                for (document in it) {

                    val image =
                        document.toObject(
                            PortfolioImage::class.java
                        )

                    imageList.add(image)
                }

                adapter.notifyDataSetChanged()
            }
    }
}