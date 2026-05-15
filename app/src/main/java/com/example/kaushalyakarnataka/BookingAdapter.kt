package com.example.kaushalyakarnataka

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BookingAdapter(

    var bookingList: ArrayList<Booking>

) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    class BookingViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        var tvBookingWorker =
            itemView.findViewById<TextView>(R.id.tvBookingWorker)

        var tvBookingCategory =
            itemView.findViewById<TextView>(R.id.tvBookingCategory)

        var tvBookingDate =
            itemView.findViewById<TextView>(R.id.tvBookingDate)

        var tvBookingTime =
            itemView.findViewById<TextView>(R.id.tvBookingTime)

        var tvBookingAddress =
            itemView.findViewById<TextView>(R.id.tvBookingAddress)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BookingViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_booking,
                parent,
                false
            )

        return BookingViewHolder(view)
    }

    override fun getItemCount(): Int {

        return bookingList.size
    }

    override fun onBindViewHolder(
        holder: BookingViewHolder,
        position: Int
    ) {

        val booking = bookingList[position]

        holder.tvBookingWorker.text =
            booking.workerName

        holder.tvBookingCategory.text =
            booking.workerCategory

        holder.tvBookingDate.text =
            "📅 ${booking.date}"

        holder.tvBookingTime.text =
            "⏰ ${booking.time}"

        holder.tvBookingAddress.text =
            "📍 ${booking.address}"
    }
}