package com.example.habittracker

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.habittracker.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private var currentCount = 0
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Создаём объект нашего биндинга и сразу передаём ему корневую вёрстку
        binding = ActivityMainBinding.inflate(layoutInflater)
        // Передаём корневой элемент вёрстки в качестве макета
        setContentView(binding.root)

        // Устанавливаем обработчик клика на кнопку
        binding.buttonAdd.setOnClickListener(::incrementCounter)
    }

    private fun incrementCounter(view: View) {
        currentCount++
        binding.textViewProgress.text = getString(R.string.progress_text, currentCount)
    }
}