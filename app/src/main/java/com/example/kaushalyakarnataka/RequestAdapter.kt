package com.example.kaushalyakarnataka

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore

class RequestAdapter(
    private val requestList: ArrayList<Booking>
) :

    RecyclerView.Adapter<RequestAdapter.RequestViewHolder>() {

    class RequestViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val tvRequestWorker:
                TextView =
            itemView.findViewById(
                R.id.tvRequestWorker
            )

        val tvRequestDate:
                TextView =
            itemView.findViewById(
                R.id.tvRequestDate
            )

        val tvRequestTime:
                TextView =
            itemView.findViewById(
                R.id.tvRequestTime
            )

        val tvRequestAddress:
                TextView =
            itemView.findViewById(
                R.id.tvRequestAddress
            )

        val tvRequestStatus:
                TextView =
            itemView.findViewById(
                R.id.tvRequestStatus
            )

        val btnAccept:
                Button =
            itemView.findViewById(
                R.id.btnAccept
            )

        val btnReject:
                Button =
            itemView.findViewById(
                R.id.btnReject
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RequestViewHolder {

        val view = LayoutInflater
            .from(parent.context)

            .inflate(
                R.layout.item_request,
                parent,
                false
            )

        return RequestViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RequestViewHolder,
        position: Int
    ) {

        val booking =
            requestList[position]

        holder.tvRequestWorker.text =
            booking.workerCategory

        holder.tvRequestDate.text =
            "Date: ${booking.date}"

        holder.tvRequestTime.text =
            "Time: ${booking.time}"

        holder.tvRequestAddress.text =
            "Address: ${booking.address}"

        holder.tvRequestStatus.text =
            booking.status

        // Status Colors

        if (booking.status == "Accepted") {

            holder.tvRequestStatus
                .setTextColor(
                    Color.parseColor("#059669")
                )
        }

        else if (booking.status == "Rejected") {

            holder.tvRequestStatus
                .setTextColor(
                    Color.parseColor("#DC2626")
                )
        }

        // Accept Button

        holder.btnAccept.setOnClickListener {

            updateBookingStatus(
                booking.bookingId,
                "Accepted"
            )

            booking.status = "Accepted"

            notifyItemChanged(position)
        }

        // Reject Button

        holder.btnReject.setOnClickListener {

            updateBookingStatus(
                booking.bookingId,
                "Rejected"
            )

            booking.status = "Rejected"

            notifyItemChanged(position)
        }
    }

    override fun getItemCount():
            Int {

        return requestList.size
    }

    private fun updateBookingStatus(
        bookingId: String,
        status: String
    ) {

        FirebaseFirestore
            .getInstance()

            .collection("bookings")

            .document(bookingId)

            .update(
                "status",
                status
            )
    }
}