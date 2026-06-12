package com.example.myapplication

import android.Manifest
import android.content.Intent
import android.net.wifi.WifiManager
import android.os.Bundle
import android.text.format.Formatter
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat

import android.content.BroadcastReceiver
import android.content.Context
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.widget.EditText
import android.widget.Toast
import okhttp3.Call
import okhttp3.Callback
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import java.io.IOException

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ActivityCompat.requestPermissions(
            this,
            arrayOf(
                Manifest.permission.ACCESS_FINE_LOCATION,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ),
            123
        )

        // legam de xml
        val btnTest = findViewById<Button>(R.id.btnTest)
        val tvInfo = findViewById<TextView>(R.id.tvInfo)

        btnTest.setOnClickListener {
            val wifiManager = applicationContext.getSystemService(WIFI_SERVICE) as WifiManager
            val info = wifiManager.connectionInfo

            val isHotspot = try {
                val method = wifiManager.javaClass.getDeclaredMethod("isWifiApEnabled")
                method.isAccessible = true
                method.invoke(wifiManager) as Boolean
            } catch (e: Exception) { false }

            val ssid = if (isHotspot) "Hotspot activ" else info.ssid

            val ipFinal = getActualIpAddress()

            val speed = if (isHotspot) "N/A" else "${info.linkSpeed} Mbps"
            val signal = if (isHotspot) "N/A" else "${info.rssi} dBm"

            val resultText = """
                Rețea (SSID): $ssid
                Adresă IP: $ipFinal
                Viteză conexiune: $speed
                Putere semnal: $signal
            """.trimIndent()

            val intent = Intent(this, WiFiInfoActivity::class.java)
            intent.putExtra("DATE_WIFI", resultText)
            startActivity(intent)
        }

        val btnScan = findViewById<Button>(R.id.btnScan)

        btnScan.setOnClickListener {
            val wifiManager = applicationContext.getSystemService(WIFI_SERVICE) as WifiManager

            val wifiScanReceiver = object : BroadcastReceiver() {
                override fun onReceive(context: Context, intent: Intent) {
                    if (ActivityCompat.checkSelfPermission(this@MainActivity, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                        val results = wifiManager.scanResults

                        var listaRetele = "Rețele găsite:\n\n"
                        for (scanResult in results) {
                            listaRetele += "- ${scanResult.SSID} (${scanResult.level} dBm)\n"
                        }

                        val intentNou = Intent(this@MainActivity, WiFiInfoActivity::class.java)
                        intentNou.putExtra("DATE_WIFI", listaRetele)
                        startActivity(intentNou)

                    }
                }
            }

            registerReceiver(wifiScanReceiver, IntentFilter(WifiManager.SCAN_RESULTS_AVAILABLE_ACTION))
            wifiManager.startScan()
        }

        val btnDownload = findViewById<Button>(R.id.btnDownload)
        btnDownload.setOnClickListener {
            val imageUrl = "https://dog.ceo/api/breeds/image/random"

            val client = OkHttpClient()
            val request = Request.Builder().url(imageUrl).build()

            client.newCall(request).enqueue(object : Callback {
                override fun onFailure(call: Call, e: IOException) {}

                override fun onResponse(call: Call, response: Response) {
                    val jsonResponse = response.body?.string()
                    val finalImageUrl = jsonResponse?.substringAfter("message\":\"")?.substringBefore("\"")

                    runOnUiThread {
                        val intent = Intent(this@MainActivity, Phone2ServerActivity::class.java)
                        intent.putExtra("IMAGINE_URL", finalImageUrl)
                        intent.putExtra("DATE_WIFI", "Imagine descărcată de la: $finalImageUrl")
                        startActivity(intent)
                    }
                }
            })
        }

        val btnOpenP2P = findViewById<Button>(R.id.btnOpenP2P)
        btnOpenP2P.setOnClickListener {
            val intent = Intent(this, RoleSelectionActivity::class.java)
            startActivity(intent)
        }
    }

    private fun getActualIpAddress(): String {
        try {
            val interfaces = java.net.NetworkInterface.getNetworkInterfaces()
            while (interfaces.hasMoreElements()) {
                val networkInterface = interfaces.nextElement()
                val addresses = networkInterface.inetAddresses
                while (addresses.hasMoreElements()) {
                    val address = addresses.nextElement()
                    if (!address.isLoopbackAddress && address is java.net.Inet4Address) {
                        return address.hostAddress ?: "N/A"
                    }
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return "IP negăsit"
    }
}