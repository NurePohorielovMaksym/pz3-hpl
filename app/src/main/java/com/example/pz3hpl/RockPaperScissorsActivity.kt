package com.example.pz3hpl

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RockPaperScissorsActivity : AppCompatActivity() {

    private var playerWins = 0
    private var computerWins = 0
    private var draws = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rps)

        val tvPlayerChoice   = findViewById<TextView>(R.id.tvPlayerChoice)
        val tvComputerChoice = findViewById<TextView>(R.id.tvComputerChoice)
        val tvRpsResult      = findViewById<TextView>(R.id.tvRpsResult)
        val tvScore          = findViewById<TextView>(R.id.tvScore)

        val choices = listOf("Камінь", "Ножиці", "Папір")
        val emoji   = mapOf("Камінь" to "🪨", "Ножиці" to "✂️", "Папір" to "📄")

        fun play(player: String) {
            val computer = choices.random()

            tvPlayerChoice.text   = "Ви: ${emoji[player]} $player"
            tvComputerChoice.text = "Комп'ютер: ${emoji[computer]} $computer"

            val result = when {
                player == computer -> {
                    draws++
                    "Нічия! 🤝"
                }
                (player == "Камінь"  && computer == "Ножиці") ||
                (player == "Ножиці" && computer == "Папір")   ||
                (player == "Папір"  && computer == "Камінь")  -> {
                    playerWins++
                    "Ви перемогли! 🎉"
                }
                else -> {
                    computerWins++
                    "Комп'ютер переміг 😔"
                }
            }
            tvRpsResult.text = result
            tvScore.text     = "Перемоги: $playerWins  |  Нічиї: $draws  |  Поразки: $computerWins"
        }

        findViewById<Button>(R.id.btnRock).setOnClickListener     { play("Камінь") }
        findViewById<Button>(R.id.btnScissors).setOnClickListener { play("Ножиці") }
        findViewById<Button>(R.id.btnPaper).setOnClickListener    { play("Папір") }

        findViewById<Button>(R.id.btnReset).setOnClickListener {
            playerWins = 0; computerWins = 0; draws = 0
            tvPlayerChoice.text   = ""
            tvComputerChoice.text = ""
            tvRpsResult.text      = ""
            tvScore.text          = "Перемоги: 0  |  Нічиї: 0  |  Поразки: 0"
        }
    }
}
