package com.krishisahay.activities

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.krishisahay.databinding.ActivityMainBinding
import com.krishisahay.utils.Translator

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupLanguageSpinner()
        setupNavigationButtons()
    }

    private fun setupLanguageSpinner() {
        val languages = listOf("English", "Hindi", "Telugu", "Marathi")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, languages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerLanguage.adapter = adapter
    }

    private fun setupNavigationButtons() {
        binding.btnChatbot.setOnClickListener {
            startActivity(Intent(this, ChatBotActivity::class.java))
        }
        binding.btnImageAnalysis.setOnClickListener {
            startActivity(Intent(this, ImageInputActivity::class.java))
        }
        binding.btnMarket.setOnClickListener {
            startActivity(Intent(this, MarketActivity::class.java))
        }
        binding.btnLabour.setOnClickListener {
            startActivity(Intent(this, LabourActivity::class.java))
        }

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupLanguageSpinner()
        setupNavigationButtons()
    }

    private fun setupLanguageSpinner() {
        val languages = listOf("English", "Hindi", "Telugu", "Marathi")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, languages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerLanguage.adapter = adapter
    }

    private fun setupNavigationButtons() {
        binding.btnChatbot.setOnClickListener {
            val selectedLanguage = Translator.getLanguageCode(binding.spinnerLanguage.selectedItem.toString())
            startActivity(
                Intent(this, ChatBotActivity::class.java)
                    .putExtra("language", selectedLanguage)
            )
        }
        binding.btnImageAnalysis.setOnClickListener {
            startActivity(Intent(this, ImageInputActivity::class.java))
        }
        binding.btnMarket.setOnClickListener {
            startActivity(Intent(this, MarketActivity::class.java))
        }
        binding.btnLabour.setOnClickListener {
            startActivity(Intent(this, LabourActivity::class.java))
        }
    }
}
