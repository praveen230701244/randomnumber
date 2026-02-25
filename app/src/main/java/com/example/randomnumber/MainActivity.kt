package com.example.randomnumber

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etMin = findViewById<EditText>(R.id.et_min)
        val etMax = findViewById<EditText>(R.id.et_max)
        val btnGenerate = findViewById<Button>(R.id.btn_generate)
        val tvResult = findViewById<TextView>(R.id.tv_result)

        btnGenerate.setOnClickListener {

            val minStr = etMin.text.toString()
            val maxStr = etMax.text.toString()

            if (minStr.isEmpty() || maxStr.isEmpty()) {
                Toast.makeText(this, "Please enter both values", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val min = minStr.toInt()
            val max = maxStr.toInt()

            if (min >= max) {
                Toast.makeText(this, "Min should be less than Max", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val randomNumber = Random.nextInt(min, max + 1)

            tvResult.text = "Generated Number: $randomNumber"
        }
    }
}