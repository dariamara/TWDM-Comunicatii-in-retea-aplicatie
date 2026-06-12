package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import coil.load

class Phone2ServerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_phone_2_server)

        val tvDate = findViewById<TextView>(R.id.tvInfo)
        val ivRezultat = findViewById<ImageView>(R.id.ivRezultat)

        val dateText = intent.getStringExtra("DATE_WIFI")
        val urlImagine = intent.getStringExtra("IMAGINE_URL")

        tvDate.text = dateText

        ivRezultat.load(urlImagine) {
            crossfade(true)
            placeholder(android.R.drawable.ic_menu_gallery)
        }
    }
}