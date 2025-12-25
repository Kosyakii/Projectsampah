package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ScanSampahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.scan_sampah)

        val lanjutkanButton = findViewById<Button>(R.id.lanjutkan_button)

        lanjutkanButton.setOnClickListener {
            // Navigate to the InputSampahActivity after scanning
            val intent = Intent(this, InputSampahActivity::class.java)
            startActivity(intent)
        }
    }
}