package com.example.myapplication

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class WiFiInfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_wi_fi_info)
        val tvDateRetea = findViewById<TextView>(R.id.tvDateRetea)

        val datePrimite = intent.getStringExtra("DATE_WIFI")

        tvDateRetea.text = datePrimite
    }
}