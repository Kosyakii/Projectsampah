package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class KonfirmasiActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.konfirmasi)

        val kembaliButton = findViewById<Button>(R.id.kembali_button)
        val prosesButton = findViewById<Button>(R.id.proses_button)

        kembaliButton.setOnClickListener {
            finish() // Kembali ke halaman sebelumnya (Penjemputan)
        }

        prosesButton.setOnClickListener {
            val intent = Intent(this, NotifikasiBerhasilActivity::class.java)
            startActivity(intent)
        }
    }
}