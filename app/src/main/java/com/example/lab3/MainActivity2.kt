package com.example.lab3

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    private var lastSelectedButton: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        val button10 = findViewById<Button>(R.id.button10)
        val button11 = findViewById<Button>(R.id.button11)
        val button12 = findViewById<Button>(R.id.button12)
        val button13 = findViewById<Button>(R.id.button13)
        val textViewError = findViewById<TextView>(R.id.textView5)

        val incorrectButtons = listOf(button10, button11, button13)

        incorrectButtons.forEach { button ->
            button.setOnClickListener {
                handleIncorrectAnswer(button, textViewError)
            }
        }

        button12.setOnClickListener {
            textViewError.visibility = View.INVISIBLE
            resetButtonColor()
            startActivity(Intent(this, MainActivity3::class.java))
        }
    }

    private fun handleIncorrectAnswer(button: Button, errorMessage: TextView) {

        resetButtonColor()

        lastSelectedButton = button
        button.setBackgroundColor(Color.RED)

        errorMessage.visibility = View.VISIBLE
    }

    private fun resetButtonColor() {
        lastSelectedButton?.setBackgroundColor(
            Color.parseColor("#FF9800")
        )
        lastSelectedButton = null
    }
}