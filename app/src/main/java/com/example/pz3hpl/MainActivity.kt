package com.example.pz3hpl

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnLevel1).setOnClickListener {
            startActivity(Intent(this, DayOfWeekActivity::class.java))
        }
        findViewById<Button>(R.id.btnLevel2).setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }
        findViewById<Button>(R.id.btnLevel3).setOnClickListener {
            startActivity(Intent(this, RockPaperScissorsActivity::class.java))
        }
        findViewById<Button>(R.id.btnLevel4).setOnClickListener {
            startActivity(Intent(this, RomanConverterActivity::class.java))
        }
    }
}
