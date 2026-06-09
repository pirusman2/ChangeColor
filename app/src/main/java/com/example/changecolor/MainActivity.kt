package com.example.changecolor

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var button: FloatingActionButton
    private lateinit var view: View

    private val colors = arrayOf(Color.GREEN, Color.BLUE, Color.BLACK, Color.MAGENTA, Color.RED,
        Color.YELLOW)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        button = findViewById(R.id.button_change)
        view = findViewById(R.id.view)

        button.setOnClickListener {
            view.setBackgroundColor(colors[Random.nextInt(colors.size)])
        }

        }

    }
