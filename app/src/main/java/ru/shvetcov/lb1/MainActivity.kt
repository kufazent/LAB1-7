package ru.shvetcov.lb1

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editName = findViewById<EditText>(R.id.editName)
        val spinnerMood = findViewById<Spinner>(R.id.spinnerMood)
        val imageMood = findViewById<ImageView>(R.id.imageMood)
        val buttonShow = findViewById<Button>(R.id.buttonShow)
        val textResult = findViewById<TextView>(R.id.textResult)

        val moods = arrayOf(
            "Веселое",
            "Грустное",
            "Злое"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            moods
        )

        spinnerMood.adapter = adapter

        buttonShow.setOnClickListener {

            val name = editName.text.toString()
            val mood = spinnerMood.selectedItem.toString()

            if (name.isEmpty()) {
                textResult.text = "Введите имя"
                return@setOnClickListener
            }

            when (mood) {

                "Веселое" -> {
                    imageMood.setImageResource(R.drawable.happy)
                    textResult.text = "$name, у тебя веселое настроение 😀"
                }

                "Грустное" -> {
                    imageMood.setImageResource(R.drawable.sad)
                    textResult.text = "$name, тебе грустно 😢"
                }

                "Злое" -> {
                    imageMood.setImageResource(R.drawable.angry)
                    textResult.text = "$name, ты злишься 😠"
                }
            }
        }
    }
}