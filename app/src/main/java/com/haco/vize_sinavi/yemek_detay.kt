package com.haco.vize_sinavi

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class yemek_detay : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.yemek_detay)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val yemekAdi = intent.getStringExtra("yemek_adi")
        val malzemeler = intent.getStringExtra("malzemeler")
        val tarif = intent.getStringExtra("tarif")

        supportActionBar?.title = yemekAdi

        val textViewMalzemeler = findViewById<TextView>(R.id.textViewMalzemeler)
        val textViewTarif = findViewById<TextView>(R.id.textViewTarif)

        textViewMalzemeler.text = "Malzemeler:\n$malzemeler"
        textViewTarif.text = "Tarif:\n$tarif"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}