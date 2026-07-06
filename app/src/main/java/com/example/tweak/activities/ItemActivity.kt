package com.example.tweak.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.tweak.R
import com.example.tweak.database.GameDatabase
import com.example.tweak.entities.GameRepository
import kotlinx.coroutines.launch

class ItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_item)

        val gameId = intent.getIntExtra("gameId", -1)

        val imgGame = findViewById<ImageView>(R.id.imgGame)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvStudio = findViewById<TextView>(R.id.tvStudio)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val tvPrice = findViewById<TextView>(R.id.tvPrice)
        val imgScreenshot1 = findViewById<ImageView>(R.id.imgScreenshot1)
        val imgScreenshot2 = findViewById<ImageView>(R.id.imgScreenshot2)
        val tvBuyTitle = findViewById<TextView>(R.id.tvBuyTitle)

        val btnCart = findViewById<ImageView>(R.id.btnCart)

        btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        val repository = GameRepository(
            GameDatabase.getDatabase(this).gameDao()
        )

        lifecycleScope.launch {

            val game = repository.getGameById(gameId)

            game?.let {

                imgGame.setImageResource(it.imageResId)

                tvTitle.text = it.title
                tvStudio.text = it.developer
                tvDescription.text = it.description

                imgScreenshot1.setImageResource(it.screenshot1ResId)
                imgScreenshot2.setImageResource(it.screenshot2ResId)

                tvPrice.text = "${it.price} ₽"
                tvBuyTitle.text = "Купить ${it.title}"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
    }
}