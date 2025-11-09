package com.example.secondactivityapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etData = findViewById<EditText>(R.id.etData)
        val btnClick = findViewById<Button>(R.id.btnClick)

        btnClick.setOnClickListener {
            val data = etData.text.toString()
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("data_key", data)
            startActivity(intent)
        }
    }
}
