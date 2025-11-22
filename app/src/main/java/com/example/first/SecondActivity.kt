package com.example.first

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textViewGreeting: TextView = findViewById(R.id.textViewGreeting)

        val username = intent.getStringExtra("USERNAME_KEY")
        textViewGreeting.text = "Привет, $username!"
    }
}