package com.example.projectboxsampah

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class RiwayatTransaksiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.riwayat_transaksi)

        val backButton = findViewById<Button>(R.id.back_button)
        backButton.setOnClickListener {
            finish() // Simply close this activity and go back
        }
    }
}