package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile)

        val dashboardButton = findViewById<Button>(R.id.dashboard_button_profile)
        val riwayatTransaksiButton = findViewById<LinearLayout>(R.id.riwayat_transaksi_button)
        val aktivitasButton = findViewById<Button>(R.id.aktivitas_button_profile)

        dashboardButton.setOnClickListener {
            finish() // Simply close this activity and go back to the previous one (Dashboard)
        }

        riwayatTransaksiButton.setOnClickListener {
            val intent = Intent(this, RiwayatTransaksiActivity::class.java)
            startActivity(intent)
        }

        aktivitasButton.setOnClickListener {
            val intent = Intent(this, AktivitasActivity::class.java)
            startActivity(intent)
        }
    }
}