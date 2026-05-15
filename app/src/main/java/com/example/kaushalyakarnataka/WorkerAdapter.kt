package com.example.kaushalyakarnataka

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class WorkerAdapter(
    private val workerList: ArrayList<Worker>
) :

    RecyclerView.Adapter<WorkerAdapter.WorkerViewHolder>() {

    class WorkerViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imgWorker:
                ImageView =
            itemView.findViewById(
                R.id.imgWorker
            )

        val tvWorkerName:
                TextView =
            itemView.findViewById(
                R.id.tvWorkerName
            )

        val tvWorkerCategory:
                TextView =
            itemView.findViewById(
                R.id.tvWorkerCategory
            )

        val tvWorkerLocation:
                TextView =
            itemView.findViewById(
                R.id.tvWorkerLocation
            )

        val tvWorkerRating:
                TextView =
            itemView.findViewById(
                R.id.tvWorkerRating
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): WorkerViewHolder {

        val view = LayoutInflater
            .from(parent.context)

            .inflate(
                R.layout.item_worker,
                parent,
                false
            )

        return WorkerViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: WorkerViewHolder,
        position: Int
    ) {

        val worker =
            workerList[position]

        holder.tvWorkerName.text =
            worker.name

        holder.tvWorkerCategory.text =
            worker.category

        holder.tvWorkerLocation.text =
            worker.location

        holder.tvWorkerRating.text =
            "⭐ ${worker.rating}"

        // Load Image

        if (worker.profileImage.isNotEmpty()) {

            Glide.with(holder.itemView.context)
                .load(worker.profileImage)
                .into(holder.imgWorker)
        }

        // Open Profile

        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                WorkerProfileActivity::class.java
            )

            intent.putExtra(
                "uid",
                worker.uid
            )

            intent.putExtra(
                "name",
                worker.name
            )

            intent.putExtra(
                "category",
                worker.category
            )

            intent.putExtra(
                "location",
                worker.location
            )

            intent.putExtra(
                "rating",
                worker.rating
            )

            intent.putExtra(
                "experience",
                worker.experience
            )

            intent.putExtra(
                "about",
                worker.about
            )

            intent.putExtra(
                "price",
                worker.price
            )

            intent.putExtra(
                "profileImage",
                worker.profileImage
            )

            holder.itemView.context
                .startActivity(intent)
        }
    }

    override fun getItemCount():
            Int {

        return workerList.size
    }
}