package ru.shvetcov.mylab7

import android.content.SharedPreferences
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class Activity1 : AppCompatActivity() {

    private lateinit var text: EditText
    private lateinit var next: Button
    private lateinit var prev: Button
    private lateinit var plusFont: Button
    private lateinit var minusFont: Button
    private lateinit var sheet: LinearLayout

    private lateinit var prefs: SharedPreferences

    private var page = 0

    private val colors = arrayOf(
        0xFFFFF3E0.toInt(),
        0xFFE3F2FD.toInt(),
        0xFFE8F5E9.toInt(),
        0xFFF3E5F5.toInt()
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity1)

        text = findViewById(R.id.text)
        next = findViewById(R.id.next)
        prev = findViewById(R.id.prev)
        plusFont = findViewById(R.id.plusFont)
        minusFont = findViewById(R.id.minusFont)
        sheet = findViewById(R.id.sheet)

        prefs = getSharedPreferences("notes", MODE_PRIVATE)

        loadPage()

        next.setOnClickListener {
            savePage()
            page = (page + 1) % colors.size
            loadPage()
        }

        prev.setOnClickListener {
            savePage()
            page = if (page - 1 < 0) colors.size - 1 else page - 1
            loadPage()
        }

        plusFont.setOnClickListener {
            text.textSize = text.textSize / resources.displayMetrics.scaledDensity + 2
        }

        minusFont.setOnClickListener {
            text.textSize = text.textSize / resources.displayMetrics.scaledDensity - 2
        }
    }

    private fun savePage() {
        prefs.edit()
            .putString("note$page", text.text.toString())
            .apply()
    }

    private fun loadPage() {
        sheet.setBackgroundColor(colors[page])
        text.setText(prefs.getString("note$page", ""))
    }

    override fun onPause() {
        super.onPause()
        savePage()
    }
}