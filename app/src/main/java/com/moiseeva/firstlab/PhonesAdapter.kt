package com.moiseeva.firstlab

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import java.util.ArrayList

class PhonesAdapter : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private var PhonesList: ArrayList<PhoneModel> = ArrayList()

    fun setupPhones(phonesList: ArrayList<PhoneModel>, sort:Boolean = false, isAscending: Boolean = false) {
        PhonesList.clear()
        val list = if (isAscending && sort) {
            phonesList.sortedBy { it.price.replace("$", "").toIntOrNull() ?: 0 }
        } else if (sort) {
            phonesList.sortedByDescending { it.price.replace("$", "").toIntOrNull() ?: 0 }
        } else phonesList
        PhonesList.addAll(list)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val itemView = layoutInflater.inflate(R.layout.recyclerview_item, parent, false)
        return PhonesViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is PhonesViewHolder) {
            holder.bind(PhonesList[position])
        }
    }

    override fun getItemCount(): Int {
        return PhonesList.size
    }

    class PhonesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvPhoneName: TextView = itemView.findViewById(R.id.tv_phone_name)
        private val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        private val tvDate: TextView = itemView.findViewById(R.id.tv_date)
        private val tvScore: TextView = itemView.findViewById(R.id.tv_score)
        private val ivFavorite: ImageView = itemView.findViewById(R.id.iv_favorite)

        fun bind(mPhones: PhoneModel) {
            tvPhoneName.text = mPhones.name
            tvPrice.text = "Launch Price: ${mPhones.price}"
            tvDate.text = "Launch Date: ${mPhones.date}"
            tvScore.text = "Camera Score: ${mPhones.score}"

            updateFavoriteIcon(mPhones.isFavorite)
            ivFavorite.setOnClickListener {
                mPhones.isFavorite = !mPhones.isFavorite
                updateFavoriteIcon(mPhones.isFavorite)
            }

        }

        private fun updateFavoriteIcon(isFavorite: Boolean) {
            if (isFavorite) {
                ivFavorite.setImageResource(R.drawable.ic_baseline_favorite_24)
            } else {
                ivFavorite.setImageResource(R.drawable.ic_baseline_favorite_border_24)
            }
        }
    }
}