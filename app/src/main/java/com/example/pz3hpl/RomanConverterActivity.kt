package com.example.pz3hpl

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RomanConverterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_roman)

        val etRoman  = findViewById<EditText>(R.id.etRoman)
        val tvResult = findViewById<TextView>(R.id.tvRomanResult)

        findViewById<Button>(R.id.btnConvert).setOnClickListener {
            val input = etRoman.text.toString().uppercase().trim()
            if (input.isEmpty()) { tvResult.text = "Введіть число"; return@setOnClickListener }

            val arabic = romanToArabic(input)
            tvResult.text = if (arabic > 0) "$input  =  $arabic"
                            else "Невірне римське число"
        }
    }

    /**
     * Converts a Roman numeral string to an Int.
     * Returns -1 if the string contains unknown characters.
     * Uses the subtractive rule: if a smaller value precedes a larger one, subtract it.
     */
    private fun romanToArabic(s: String): Int {
        val values = mapOf(
            'I' to 1,  'V' to 5,   'X' to 10,  'L' to 50,
            'C' to 100, 'D' to 500, 'M' to 1000
        )
        var result = 0
        var prev   = 0
        for (ch in s.reversed()) {
            val curr = values[ch] ?: return -1
            if (curr < prev) result -= curr else result += curr
            prev = curr
        }
        return result
    }
}
