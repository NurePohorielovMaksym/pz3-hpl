package com.example.pz3hpl

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DayOfWeekActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_day_of_week)

        val etNumber = findViewById<EditText>(R.id.etDayNumber)
        val btnGet   = findViewById<Button>(R.id.btnGetDay)
        val tvResult = findViewById<TextView>(R.id.tvDayResult)

        btnGet.setOnClickListener {
            val input = etNumber.text.toString().trim()
            if (input.isEmpty()) {
                tvResult.text = "Введіть число"
                return@setOnClickListener
            }
            val day = when (input.toIntOrNull()) {
                1    -> "Понеділок"
                2    -> "Вівторок"
                3    -> "Середа"
                4    -> "Четвер"
                5    -> "П'ятниця"
                6    -> "Субота"
                7    -> "Неділя"
                else -> "Невірний номер (введіть 1–7)"
            }
            tvResult.text = day
        }
    }
}
