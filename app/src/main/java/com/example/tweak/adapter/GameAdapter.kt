package com.example.tweak.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tweak.R
import com.example.tweak.activities.ItemActivity
import com.example.tweak.entities.Game

class GameAdapter(
    private val games: List<Game>
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val image: ImageView = itemView.findViewById(R.id.imgGame)

        val price: TextView = itemView.findViewById(R.id.tvPrice)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)

        return GameViewHolder(view)

    }

    override fun getItemCount(): Int = games.size

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {

        val game = games[position]

        holder.image.setImageResource(game.imageResId)
        holder.price.text = "${game.price} ₽"

        holder.itemView.setOnClickListener {

            val intent = Intent(holder.itemView.context, ItemActivity::class.java)

            intent.putExtra("gameId", game.id)

            holder.itemView.context.startActivity(intent)

        }

    }

}