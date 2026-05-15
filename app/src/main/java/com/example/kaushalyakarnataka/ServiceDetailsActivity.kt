package com.example.kaushalyakarnataka

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ServiceDetailsActivity : AppCompatActivity() {

    lateinit var tvServiceTitle: TextView

    lateinit var tvServicePrice: TextView

    lateinit var tvServiceDescription: TextView

    lateinit var btnBookService: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_service_details)

        tvServiceTitle =
            findViewById(R.id.tvServiceTitle)

        tvServicePrice =
            findViewById(R.id.tvServicePrice)

        tvServiceDescription =
            findViewById(R.id.tvServiceDescription)

        btnBookService =
            findViewById(R.id.btnBookService)

        val serviceName =
            intent.getStringExtra("serviceName")

        val servicePrice =
            intent.getStringExtra("servicePrice")

        tvServiceTitle.text = serviceName

        tvServicePrice.text =
            "₹$servicePrice"

        tvServiceDescription.text =
            "Professional $serviceName service with experienced workers, quality materials, and reliable support."

        btnBookService.setOnClickListener {

            val intent = Intent(
                this,
                BookingActivity::class.java
            )

            startActivity(intent)
        }
    }
}