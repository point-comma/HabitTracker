package com.example.habittracker

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.habittracker.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Свойство-счётчик. Ключевое слово var — переменная, которую можно менять.
    private var currentCount = 0
    // Ссылка на сгенерированный класс для доступа к UI-элементам. lateinit — обещание проинициализировать позже.
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Создаём объект нашего биндинга и сразу передаём ему корневую вёрстку
        binding = ActivityMainBinding.inflate(layoutInflater)
        // Передаём корневой элемент вёрстки в качестве макета
        setContentView(binding.root)

        // Устанавливаем обработчик клика на кнопку
        binding.buttonAdd.setOnClickListener {
            // Увеличиваем счётчик
            currentCount++
            // Меняем текст у TextView. Символ $ в строке подставляет значение переменной (строковая интерполяция)
            binding.textViewProgress.text = getString(R.string.progress_text, currentCount)
        }
    }
}