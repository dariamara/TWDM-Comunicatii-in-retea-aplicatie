package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoleSelectionActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_role_selection)

        findViewById<Button>(R.id.btnChooseServer).setOnClickListener {
            startActivity(Intent(this, ServerActivity::class.java))
        }

        findViewById<Button>(R.id.btnChooseClient).setOnClickListener {
            startActivity(Intent(this, ClientActivity::class.java))
        }
    }
}