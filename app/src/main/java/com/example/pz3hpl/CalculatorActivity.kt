package com.example.pz3hpl

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val etA    = findViewById<EditText>(R.id.etNumA)
        val etB    = findViewById<EditText>(R.id.etNumB)
        val tvRes  = findViewById<TextView>(R.id.tvCalcResult)

        // Returns parsed pair or shows error and returns null
        fun nums(): Pair<Double, Double>? {
            val a = etA.text.toString().toDoubleOrNull()
            val b = etB.text.toString().toDoubleOrNull()
            if (a == null || b == null) { tvRes.text = "Введіть два числа"; return null }
            return Pair(a, b)
        }

        // Pretty-print: drop trailing zeros for whole results
        fun fmt(v: Double): String =
            if (v == kotlin.math.floor(v) && !v.isInfinite()) v.toLong().toString()
            else "%.6f".format(v).trimEnd('0').trimEnd('.')

        findViewById<Button>(R.id.btnAdd).setOnClickListener {
            nums()?.let { (a, b) -> tvRes.text = "${fmt(a)} + ${fmt(b)} = ${fmt(a + b)}" }
        }
        findViewById<Button>(R.id.btnSub).setOnClickListener {
            nums()?.let { (a, b) -> tvRes.text = "${fmt(a)} − ${fmt(b)} = ${fmt(a - b)}" }
        }
        findViewById<Button>(R.id.btnMul).setOnClickListener {
            nums()?.let { (a, b) -> tvRes.text = "${fmt(a)} × ${fmt(b)} = ${fmt(a * b)}" }
        }
        findViewById<Button>(R.id.btnDiv).setOnClickListener {
            nums()?.let { (a, b) ->
                if (b == 0.0) tvRes.text = "Ділення на нуль!"
                else tvRes.text = "${fmt(a)} ÷ ${fmt(b)} = ${fmt(a / b)}"
            }
        }
    }
}
