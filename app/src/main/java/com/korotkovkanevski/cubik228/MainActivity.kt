package com.korotkovkanevski.cubik228

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.korotkovkanevski.cubik228.databinding.ActivityMainBinding  // ИМПОРТ БИНДИНГА
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    // 1. Объявляем переменную для binding
    // lateinit - говорим "инициализируй позже"
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 2. Инициализируем binding
        // inflate - "надуваем" наш layout из XML
        binding = ActivityMainBinding.inflate(layoutInflater)

        // 3. Устанавливаем корневое view
        // binding.root - это весь наш LinearLayout
        setContentView(binding.root)

        // 4. Вешаем обработчик на кнопку
        binding.buttonGenerate.setOnClickListener {
            // Генерируем случайное число от 1 до 6
            val randomNumber = Random.nextInt(1, 7) // 7 не включается!

            // 5. Форматируем строку с числом
            // getString берет текст из strings.xml и подставляет число
            val resultText = getString(R.string.result_text, randomNumber)

            // 6. Устанавливаем текст в TextView
            binding.textViewResult.text = resultText
        }
    }
}