package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AktivitasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.aktivitas)

        val dashboardButton = findViewById<Button>(R.id.dashboard_button_aktivitas)
        val profileButton = findViewById<Button>(R.id.profil_button_aktivitas)
        val scanButton = findViewById<Button>(R.id.scan_button) // Make sure this ID exists in aktivitas.xml

        dashboardButton.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        profileButton.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            finish() // Finish this activity to avoid it staying in the back stack
        }

        scanButton.setOnClickListener {
            val intent = Intent(this, ScanSampahActivity::class.java)
            startActivity(intent)
        }
    }
}