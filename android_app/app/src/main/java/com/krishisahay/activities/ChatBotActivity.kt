package com.krishisahay.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.krishisahay.adapters.ChatAdapter
import com.krishisahay.api.ApiClient
import com.krishisahay.databinding.ActivityChatbotBinding
import com.krishisahay.models.ChatMessage
import com.krishisahay.repository.AdvisoryRepository
import kotlinx.coroutines.launch

class ChatBotActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChatbotBinding
    private lateinit var chatAdapter: ChatAdapter
    private val messages = mutableListOf<ChatMessage>()
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }
    private var selectedLanguage: String = "en"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChatbotBinding.inflate(layoutInflater)
        setContentView(binding.root)

        selectedLanguage = intent.getStringExtra("language") ?: "en"
        setupRecyclerView()
        setupSendButton()
        setupClearButton()
    }

    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter(messages)
        binding.recyclerViewChat.apply {
            layoutManager = LinearLayoutManager(this@ChatBotActivity)
            adapter = chatAdapter
        }
    }

    private fun setupSendButton() {
        binding.btnSend.setOnClickListener {
            val question = binding.etQuestion.text.toString().trim()
            if (question.isEmpty()) return@setOnClickListener

            addMessage(ChatMessage(question, isUser = true))
            binding.etQuestion.setText("")

            lifecycleScope.launch {
                try {
                    val response = repository.getAdvice(question, selectedLanguage)
                    addMessage(ChatMessage(response.answer, isUser = false))
                } catch (e: Exception) {
                    addMessage(ChatMessage("Error: ${e.message}", isUser = false))
                }
            }
        }
    }

    private fun setupClearButton() {
        binding.btnClear.setOnClickListener {
            messages.clear()
            chatAdapter.notifyDataSetChanged()
        }
    }

    private fun addMessage(message: ChatMessage) {
        messages.add(message)
        chatAdapter.notifyItemInserted(messages.size - 1)
        binding.recyclerViewChat.scrollToPosition(messages.size - 1)
    }
}
