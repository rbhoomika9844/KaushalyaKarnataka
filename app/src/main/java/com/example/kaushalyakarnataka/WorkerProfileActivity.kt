package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.firestore.FirebaseFirestore

class WorkerProfileActivity : AppCompatActivity() {

    lateinit var imgProfile: ImageView

    lateinit var tvName: TextView

    lateinit var tvCategory: TextView

    lateinit var tvLocation: TextView

    lateinit var tvRating: TextView

    lateinit var tvExperience: TextView

    lateinit var tvAbout: TextView

    lateinit var tvPrice: TextView

    lateinit var btnBookNow: Button

    lateinit var recyclerPortfolio:
            RecyclerView

    lateinit var portfolioList:
            ArrayList<PortfolioImage>

    lateinit var portfolioAdapter:
            PortfolioAdapter

    lateinit var db:
            FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_worker_profile
        )

        imgProfile =
            findViewById(R.id.imgProfile)

        tvName =
            findViewById(R.id.tvName)

        tvCategory =
            findViewById(R.id.tvCategory)

        tvLocation =
            findViewById(R.id.tvLocation)

        tvRating =
            findViewById(R.id.tvRating)

        tvExperience =
            findViewById(R.id.tvExperience)

        tvAbout =
            findViewById(R.id.tvAbout)

        tvPrice =
            findViewById(R.id.tvPrice)

        btnBookNow =
            findViewById(R.id.btnBookNow)

        recyclerPortfolio =
            findViewById(R.id.recyclerPortfolio)

        recyclerPortfolio.layoutManager =
            LinearLayoutManager(this)

        portfolioList = ArrayList()

        portfolioAdapter =
            PortfolioAdapter(portfolioList)

        recyclerPortfolio.adapter =
            portfolioAdapter

        db = FirebaseFirestore.getInstance()

        // Receive Data

        val workerId =
            intent.getStringExtra("uid")

        val name =
            intent.getStringExtra("name")

        val category =
            intent.getStringExtra("category")

        val location =
            intent.getStringExtra("location")

        val rating =
            intent.getStringExtra("rating")

        val experience =
            intent.getStringExtra("experience")

        val about =
            intent.getStringExtra("about")

        val price =
            intent.getStringExtra("price")

        val profileImage =
            intent.getStringExtra("profileImage")

        // Set Data

        tvName.text = name

        tvCategory.text = category

        tvLocation.text = location

        tvRating.text = "⭐ $rating"

        tvExperience.text = experience

        tvAbout.text = about

        tvPrice.text = "₹$price"

        // Load Profile Image

        if (!profileImage.isNullOrEmpty()) {

            Glide.with(this)
                .load(profileImage)
                .into(imgProfile)
        }

        // Load Portfolio

        loadPortfolio(workerId)

        // Book Worker

        btnBookNow.setOnClickListener {

            val intent = Intent(
                this,
                BookingActivity::class.java
            )

            intent.putExtra(
                "workerId",
                workerId
            )

            intent.putExtra(
                "name",
                name
            )

            intent.putExtra(
                "category",
                category
            )

            startActivity(intent)
        }
    }

    private fun loadPortfolio(
        workerId: String?
    ) {

        if (workerId == null) return

        db.collection("workers")
            .document(workerId)

            .collection("portfolio")

            .get()

            .addOnSuccessListener {

                portfolioList.clear()

                for (document in it) {

                    val image =
                        document.toObject(
                            PortfolioImage::class.java
                        )

                    portfolioList.add(image)
                }

                portfolioAdapter.notifyDataSetChanged()
            }
    }
}