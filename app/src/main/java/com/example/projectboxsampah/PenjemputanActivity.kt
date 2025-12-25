package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PenjemputanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.penjemputan)

        val kembaliButton = findViewById<Button>(R.id.kembali_button)
        val lanjutButton = findViewById<Button>(R.id.lanjut_button)

        kembaliButton.setOnClickListener {
            finish() // Menutup aktivitas ini dan kembali ke halaman sebelumnya
        }

        lanjutButton.setOnClickListener {
            val intent = Intent(this, KonfirmasiActivity::class.java)
            startActivity(intent)
        }
    }
}