package com.example.lab3android

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.title = getString(R.string.app_name)

        val recyclerView: RecyclerView = findViewById(R.id.rvTips)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val tips = TipsData.getTips()
        val adapter = TipAdapter(this, tips)
        recyclerView.adapter = adapter
    }
}