package ru.shvetcov.mylab4

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {
    // Объявление переменных для компонентов
    private lateinit var buttonClick: Button
    private lateinit var buttonCounter: Button
    private lateinit var imageViewCounter: ImageView
    private lateinit var textViewCounter1: TextView
    private lateinit var textViewImageCounter: TextView
    private lateinit var mainLayout: ConstraintLayout

    // Переменные для счетчиков
    private var count1 = 0      // Для первой кнопки
    private var countImage = 0  // Для изображения

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация компонентов
        buttonClick = findViewById(R.id.buttonClick)
        buttonCounter = findViewById(R.id.buttonCounter)
        imageViewCounter = findViewById(R.id.imageViewCounter)
        textViewCounter1 = findViewById(R.id.textViewCounter1)
        textViewImageCounter = findViewById(R.id.textViewImageCounter)
        mainLayout = findViewById(R.id.main)

        // Установка начальных значений счетчиков
        updateCounterTexts()

        // Обработка нажатия на первую кнопку
        buttonClick.setOnClickListener {
            count1++
            updateCounterTexts()
        }

        // Обработка нажатия на вторую кнопку
        buttonCounter.setOnClickListener {
            changeTextAndBackground()
        }

        // Обработка нажатия на изображение (задание для самостоятельной работы)
        imageViewCounter.setOnClickListener {
            countImage++
            updateCounterTexts()
        }
    }

    // Функция обновления текста счетчиков
    private fun updateCounterTexts() {
        textViewCounter1.text = "Нажатий: $count1"
        textViewImageCounter.text = "Нажатий на картинку: $countImage"
    }

    // Функция для изменения параметров текста и фона по нажатию на вторую кнопку
    private fun changeTextAndBackground() {
        // Меняем цвет фона на случайный светлый оттенок
        val randomColor = Color.rgb(
            (100..200).random(),
            (100..200).random(),
            (100..200).random()
        )
        mainLayout.setBackgroundColor(randomColor)

        // Меняем размер текста у первого TextView
        val randomSize = (18..28).random().toFloat()
        textViewCounter1.textSize = randomSize

        // Меняем цвет текста у первого TextView на случайный
        val randomTextColor = Color.rgb(
            (0..255).random(),
            (0..255).random(),
            (0..255).random()
        )
        textViewCounter1.setTextColor(randomTextColor)

        // Меняем размер текста у второго TextView
        textViewImageCounter.textSize = (16..24).random().toFloat()

        // Меняем цвет текста у второго TextView на случайный
        textViewImageCounter.setTextColor(
            Color.rgb(
                (0..255).random(),
                (0..255).random(),
                (0..255).random()
            )
        )
    }
}