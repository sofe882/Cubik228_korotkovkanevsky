package com.korotkovkanevski.cubik228

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.korotkovkanevski.cubik228.databinding.ActivityMainBinding 
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)


        setContentView(binding.root)

        binding.buttonGenerate.setOnClickListener {
        
            val randomNumber = Random.nextInt(1, 7)

           
            val resultText = getString(R.string.result_text, randomNumber)

            binding.textViewResult.text = resultText
        }
    }
}
