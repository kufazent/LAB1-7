package com.example.lab3

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity4 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main4)

        val exitButton = findViewById<Button>(R.id.ButtonStart)

        exitButton.setOnClickListener {
            finishAffinity()
            System.exit(0)
        }
    }
}