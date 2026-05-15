package com.example.kaushalyakarnataka

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage

class EditProfileActivity : AppCompatActivity() {

    lateinit var imgProfile: ImageView

    lateinit var btnChooseImage: Button

    lateinit var etName: EditText

    lateinit var etCategory: EditText

    lateinit var etLocation: EditText

    lateinit var etExperience: EditText

    lateinit var etAbout: EditText

    lateinit var etPrice: EditText

    lateinit var btnSaveProfile: Button

    lateinit var auth: FirebaseAuth

    lateinit var db: FirebaseFirestore

    lateinit var storage: FirebaseStorage

    var imageUri: Uri? = null

    // Modern Image Picker

    private val imagePickerLauncher =

        registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri ->

            if (uri != null) {

                imageUri = uri

                imgProfile.setImageURI(uri)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_edit_profile
        )

        imgProfile =
            findViewById(R.id.imgProfile)

        btnChooseImage =
            findViewById(R.id.btnChooseImage)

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

        btnSaveProfile =
            findViewById(R.id.btnSaveProfile)

        auth = FirebaseAuth.getInstance()

        db = FirebaseFirestore.getInstance()

        storage = FirebaseStorage.getInstance()

        loadProfile()

        // Choose Image

        btnChooseImage.setOnClickListener {

            chooseImage()
        }

        // Save Profile

        btnSaveProfile.setOnClickListener {

            uploadImageAndSaveProfile()
        }
    }

    private fun chooseImage() {

        imagePickerLauncher.launch("image/*")
    }

    private fun uploadImageAndSaveProfile() {

        val uid =
            auth.currentUser?.uid ?: return

        // Upload New Image

        if (imageUri != null) {

            val ref = storage.reference
                .child("profileImages/$uid.jpg")

            ref.putFile(imageUri!!)

                .addOnSuccessListener {

                    ref.downloadUrl
                        .addOnSuccessListener {

                            saveProfile(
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

        // Save Without New Image

        else {

            db.collection("workers")
                .document(uid)
                .get()

                .addOnSuccessListener {

                    val oldImage =
                        it.getString("profileImage")
                            ?: ""

                    saveProfile(oldImage)
                }
        }
    }

    private fun saveProfile(
        imageUrl: String
    ) {

        val uid =
            auth.currentUser?.uid ?: return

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

            "rating" to "4.8",

            "profileImage" to imageUrl
        )

        db.collection("workers")
            .document(uid)
            .set(worker)

            .addOnSuccessListener {

                Toast.makeText(
                    this,
                    "Profile Updated",
                    Toast.LENGTH_SHORT
                ).show()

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

    private fun loadProfile() {

        val uid =
            auth.currentUser?.uid ?: return

        db.collection("workers")
            .document(uid)
            .get()

            .addOnSuccessListener {

                etName.setText(
                    it.getString("name")
                )

                etCategory.setText(
                    it.getString("category")
                )

                etLocation.setText(
                    it.getString("location")
                )

                etExperience.setText(
                    it.getString("experience")
                )

                etAbout.setText(
                    it.getString("about")
                )

                etPrice.setText(
                    it.getString("price")
                )

                val imageUrl =
                    it.getString(
                        "profileImage"
                    )

                if (
                    !imageUrl.isNullOrEmpty()
                ) {

                    Glide.with(this)
                        .load(imageUrl)
                        .into(imgProfile)
                }
            }
    }
}