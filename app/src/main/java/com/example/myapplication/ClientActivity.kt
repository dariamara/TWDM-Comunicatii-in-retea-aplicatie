package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ClientActivity : AppCompatActivity() {
    private lateinit var etRemoteIP: EditText
    private lateinit var etMessage: EditText
    private lateinit var btnSendMessage: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_client)

        etRemoteIP = findViewById<EditText>(R.id.etRemoteIP)
        etMessage = findViewById<EditText>(R.id.etMessage)
        btnSendMessage = findViewById<Button>(R.id.btnSendMessage)

        btnSendMessage.setOnClickListener {
            val ip = etRemoteIP.text.toString()
            sendMessage(ip)
        }
    }

    private fun sendMessage(ip: String) {
        Thread {
            try {
                val socket = java.net.Socket(ip, 8080)
                val writer = java.io.PrintWriter(socket.getOutputStream(), true)
                val mesaj = etMessage.text.toString().ifEmpty { "Mesaj test implicit" }
                writer.println(mesaj)
                socket.close()
                runOnUiThread { Toast.makeText(this, "Trimis!", Toast.LENGTH_SHORT).show() }
            } catch (e: Exception) {
                runOnUiThread { Toast.makeText(this, "Eroare conexiune!", Toast.LENGTH_SHORT).show() }
            }
        }.start()
    }
}