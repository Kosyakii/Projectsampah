package com.example.projectboxsampah

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter

class InputSampahActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.input_sampah)

        val backButton = findViewById<Button>(R.id.back_button)
        val lanjutButton = findViewById<Button>(R.id.lanjut_button)

        // --- Spinner Setup ---
        // You would fetch these lists from your data source
        val jenisSampahArray = arrayOf("Jenis Sampah", "Plastik", "Kertas", "Logam", "Kaca")
        val beratArray = arrayOf("0 Kg", "1 Kg", "2 Kg", "3 Kg", "4 Kg", "5 Kg")
        val poinArray = arrayOf("Poin/Kg", "100", "200", "300")
        val subJenisArray = arrayOf("Jenis Sub Sampah", "Botol PET", "Kardus", "Kaleng Aluminium")

        // Find Spinners
        val jenisSampahSpinner = findViewById<Spinner>(R.id.jenis_sampah_spinner)
        val beratSpinner = findViewById<Spinner>(R.id.berat_spinner)
        val poinSpinner = findViewById<Spinner>(R.id.poin_spinner)
        val subSampahSpinner = findViewById<Spinner>(R.id.sub_sampah_spinner)

        // Create Adapters
        val jenisSampahAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, jenisSampahArray)
        val beratAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, beratArray)
        val poinAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, poinArray)
        val subSampahAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, subJenisArray)

        // Set dropdown view resource
        jenisSampahAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        beratAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        poinAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        subSampahAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        // Apply Adapters to Spinners
        jenisSampahSpinner.adapter = jenisSampahAdapter
        beratSpinner.adapter = beratAdapter
        poinSpinner.adapter = poinAdapter
        subSampahSpinner.adapter = subSampahAdapter

        // --- Button Listeners ---
        backButton.setOnClickListener {
            finish() // Go back to the previous activity (Dashboard)
        }

        lanjutButton.setOnClickListener {
            val intent = Intent(this, PenjemputanActivity::class.java)
            startActivity(intent)
        }
    }
}