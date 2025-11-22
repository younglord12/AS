package com.example.first

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextUsername: EditText = findViewById(R.id.editTextUsername)
        val buttonSend: Button = findViewById(R.id.buttonSend)
        val imageView: ImageView = findViewById(R.id.imageViewLogo)
        imageView.setImageResource(R.drawable.jpg)

        buttonSend.setOnClickListener {
            val username = editTextUsername.text.toString()

            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("USERNAME_KEY", username)
            }

            startActivity(intent)
        }
    }
}