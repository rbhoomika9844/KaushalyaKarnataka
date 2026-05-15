package com.example.kaushalyakarnataka

data class Booking(

    var bookingId: String = "",

    var customerId: String = "",

    var workerId: String = "",

    var workerName: String = "",

    var workerCategory: String = "",

    var date: String = "",

    var time: String = "",

    var address: String = "",

    var status: String = "Pending"
)