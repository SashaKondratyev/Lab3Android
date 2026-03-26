package com.example.lab3android

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Включаем кнопку "Назад"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val dayNumber = intent.getIntExtra("day_number", 1)
        val title = intent.getStringExtra("title") ?: ""
        val fullDescription = intent.getStringExtra("full_description") ?: ""
        val imageRes = intent.getIntExtra("image_res", R.drawable.placeholder)

        // Заголовок ActionBar: "День 1" или "Day 1"
        supportActionBar?.title = "${getString(R.string.title_activity_detail)} $dayNumber"

        // Текст в теле экрана
        findViewById<TextView>(R.id.tvDayNumber).text = "${getString(R.string.title_activity_detail)} $dayNumber"
        findViewById<TextView>(R.id.tvTitle).text = title
        findViewById<TextView>(R.id.tvFullDescription).text = fullDescription
        findViewById<ImageView>(R.id.ivDetailImage).setImageResource(imageRes)
    }

    // Обработка нажатия на стрелку "Назад"
    override fun onSupportNavigateUp(): Boolean {
        finish()  // Закрывает текущий экран и возвращает на предыдущий
        return true
    }
}