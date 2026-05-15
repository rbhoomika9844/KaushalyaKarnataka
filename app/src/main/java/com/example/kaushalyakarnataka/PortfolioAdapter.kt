package com.example.kaushalyakarnataka

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class PortfolioAdapter(
    private val imageList:
    ArrayList<PortfolioImage>
) :

    RecyclerView.Adapter<
            PortfolioAdapter.PortfolioViewHolder>() {

    class PortfolioViewHolder(
        itemView: View
    ) :

        RecyclerView.ViewHolder(itemView) {

        val imgPortfolio:
                ImageView =
            itemView.findViewById(
                R.id.imgPortfolio
            )
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PortfolioViewHolder {

        val view = LayoutInflater
            .from(parent.context)

            .inflate(
                R.layout.item_portfolio,
                parent,
                false
            )

        return PortfolioViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: PortfolioViewHolder,
        position: Int
    ) {

        val image =
            imageList[position]

        Glide.with(holder.itemView.context)
            .load(image.imageUrl)
            .into(holder.imgPortfolio)
    }

    override fun getItemCount():
            Int {

        return imageList.size
    }
}