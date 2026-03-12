package com.example.temperature

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempInput = findViewById<EditText>(R.id.etTemperature)
        val cToF = findViewById<Button>(R.id.btnCtoF)
        val fToC = findViewById<Button>(R.id.btnFtoC)
        val result = findViewById<TextView>(R.id.tvResult)

        cToF.setOnClickListener {
            val celsius = tempInput.text.toString().toDouble()
            val fahrenheit = (celsius * 9 / 5) + 32
            result.text = "Fahrenheit = $fahrenheit °F"
        }

        fToC.setOnClickListener {
            val fahrenheit = tempInput.text.toString().toDouble()
            val celsius = (fahrenheit - 32) * 5 / 9
            result.text = "Celsius = $celsius °C"
        }
    }
}

