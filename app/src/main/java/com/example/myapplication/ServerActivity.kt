package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ServerActivity : AppCompatActivity() {
    private lateinit var tvInbox: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_server)

        tvInbox = findViewById(R.id.tvInbox)
        findViewById<Button>(R.id.btnStartServer).setOnClickListener {
            startServer()
        }
    }

    private fun startServer() {
        Thread {
            try {
                val serverSocket = java.net.ServerSocket(8080)
                runOnUiThread { Toast.makeText(this, "Server pornit!", Toast.LENGTH_SHORT).show() }
                while (true) {
                    val clientSocket = serverSocket.accept()
                    val mesaj = clientSocket.getInputStream().bufferedReader().readLine()
                    runOnUiThread { tvInbox.append("\n• $mesaj") }
                    clientSocket.close()
                }
            } catch (e: Exception) { e.printStackTrace() }
        }.start()
    }
}