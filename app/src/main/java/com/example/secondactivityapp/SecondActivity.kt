package com.example.secondactivityapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.Intent

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tvData = findViewById<TextView>(R.id.tvData)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Receive data from first activity
        val intent = intent
        val receivedData = intent.getStringExtra("data_key")
        tvData.text = receivedData

        // Optional: go back to main activity
        btnBack.setOnClickListener {
            val backIntent = Intent(this, MainActivity::class.java)
            startActivity(backIntent)
            finish()
        }
    }
}
