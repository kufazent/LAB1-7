package ru.shvetcov.mylab6

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class SecondActivity : AppCompatActivity() {

    private var targetNumber = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val min = intent.getIntExtra("MIN", 1)
        val max = intent.getIntExtra("MAX", 100)

        targetNumber = Random.nextInt(min, max + 1)

        val textRange = findViewById<TextView>(R.id.textRange)
        val editUserGuess = findViewById<EditText>(R.id.editUserGuess)
        val btnCheckGuess = findViewById<Button>(R.id.btnCheckGuess)
        val textResult = findViewById<TextView>(R.id.textResult)

        textRange.text = "Приложение загадало число от $min до $max. Попробуйте угадать!"

        btnCheckGuess.setOnClickListener {
            val userGuessStr = editUserGuess.text.toString()
            if (userGuessStr.isEmpty()) return@setOnClickListener

            val userGuess = userGuessStr.toInt()

            when {
                userGuess < targetNumber -> textResult.text = "Загаданное число БОЛЬШЕ!"
                userGuess > targetNumber -> textResult.text = "Загаданное число МЕНЬШЕ!"
                else -> textResult.text = "Вы угадали! Это было число $targetNumber! 🎯"
            }
        }
    }
}