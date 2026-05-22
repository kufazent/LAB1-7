package ru.shvetcov.mylab5

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.LinearLayout
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val rButton: Button = findViewById(R.id.red_button)
        val yButton: Button = findViewById(R.id.yellow_button)
        val gButton: Button = findViewById(R.id.green_button)
        val textView: TextView = findViewById(R.id.textView)
        val rLayout: LinearLayout = findViewById(R.id.root_layout)

        rButton.setOnClickListener {
            textView.text = "Красный"
            textView.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 24f)
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor))
        }

        yButton.setOnClickListener {
            textView.text = "Желтый"
            textView.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 34f)
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor))
        }

        gButton.setOnClickListener {
            textView.text = "Зеленый"
            textView.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 44f)
            rLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor))
        }
    }
}