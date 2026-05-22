package ru.shvetcov.mylab6

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentMin = 0
    private var currentMax = 0
    private var appGuess = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editMin = findViewById<EditText>(R.id.editMin)
        val editMax = findViewById<EditText>(R.id.editMax)
        val btnInitSearch = findViewById<Button>(R.id.btnInitSearch)
        val textAppGuess = findViewById<TextView>(R.id.textAppGuess)

        val btnLess = findViewById<Button>(R.id.btnLess)
        val btnEqual = findViewById<Button>(R.id.btnEqual)
        val btnMore = findViewById<Button>(R.id.btnMore)
        val btnToSecondActivity = findViewById<Button>(R.id.btnToSecondActivity)
        fun askNext() {
            appGuess = (currentMin + currentMax) / 2
            textAppGuess.text = "Ваше число: $appGuess?"
        }

        btnInitSearch.setOnClickListener {
            val minStr = editMin.text.toString()
            val maxStr = editMax.text.toString()

            if (minStr.isEmpty() || maxStr.isEmpty()) {
                Toast.makeText(this, "Заполните диапазон!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            currentMin = minStr.toInt()
            currentMax = maxStr.toInt()

            if (currentMin >= currentMax) {
                Toast.makeText(this, "Минимум должен быть меньше максимума", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Показываем кнопки управления
            btnLess.visibility = View.VISIBLE
            btnEqual.visibility = View.VISIBLE
            btnMore.visibility = View.VISIBLE

            askNext()
        }

        btnLess.setOnClickListener {
            if (currentMin <= currentMax) {
                currentMax = appGuess - 1
                if (currentMin > currentMax) {
                    textAppGuess.text = "Кажется, кто-то ошибся в подсказках!"
                } else {
                    askNext()
                }
            }
        }

        btnMore.setOnClickListener {
            if (currentMin <= currentMax) {
                currentMin = appGuess + 1
                if (currentMin > currentMax) {
                    textAppGuess.text = "Кажется, кто-то ошибся в подсказках!"
                } else {
                    askNext()
                }
            }
        }

        btnEqual.setOnClickListener {
            textAppGuess.text = "Ура! Приложение угадало число $appGuess! 🎉"
        }
        btnToSecondActivity.setOnClickListener {
            val minStr = editMin.text.toString()
            val maxStr = editMax.text.toString()

            if (minStr.isEmpty() || maxStr.isEmpty()) {
                Toast.makeText(this, "Задайте диапазон перед переходом!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, SecondActivity::class.java).apply {
                putExtra("MIN", minStr.toInt())
                putExtra("MAX", maxStr.toInt())
            }
            startActivity(intent)
        }
    }
}