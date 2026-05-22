package ru.shvetcov.lb2

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val followButton = findViewById<Button>(R.id.followButton)

        followButton.setOnClickListener {
            Toast.makeText(
                this,
                "Вы подписались",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}