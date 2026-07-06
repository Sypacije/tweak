package com.example.tweak.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tweak.R
import com.example.tweak.adapter.GameAdapter
import com.example.tweak.database.DatabaseInitializer
import com.example.tweak.database.GameDatabase
import com.example.tweak.entities.GameRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var rvGames: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        rvGames = findViewById(R.id.rvGames)
        rvGames.layoutManager = GridLayoutManager(this, 2)

        val db = GameDatabase.getDatabase(this)
        val repository = GameRepository(db.gameDao())

        lifecycleScope.launch {

            // При первом запуске заполнить базу
            if (repository.getAllGames().isEmpty()) {
                repository.insertGames(DatabaseInitializer.games)
            }

            val games = repository.getAllGames()

            withContext(Dispatchers.Main) {
                rvGames.adapter = GameAdapter(games)
            }

        }

        findViewById<ImageButton>(R.id.btnCart).setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnHome).setOnClickListener { }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener {
            finish()
        }

        findViewById<ImageButton>(R.id.btnSearch).setOnClickListener { }
    }
}