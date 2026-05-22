package com.example.androidlaba1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageButton
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        var textView : TextView = findViewById<TextView>(R.id.textView)
        var textView3 : TextView = findViewById<TextView>(R.id.textView3)
        var imageButton : ImageButton = findViewById(R.id.imageButton)
        var editText : EditText = findViewById(R.id.editText)
        var editText1 : EditText = findViewById(R.id.editText1)
        imageButton.setOnClickListener {
            if (editText.text.isEmpty()){
                textView.text = "Hello, friends"
                } else {
                textView.text = "Hello, " + editText.text
            }
            if (editText1.text.isEmpty()) {
                textView3.text = "Вы не ввели настроение"
                } else {
                    textView3.text = "Ваше настроение " + editText1.text
            }
        }
    }
}