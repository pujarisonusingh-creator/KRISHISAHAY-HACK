package com.krishisahay.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.krishisahay.api.ApiClient
import com.krishisahay.databinding.ActivityLabourBinding
import com.krishisahay.models.Farmer
import com.krishisahay.repository.AdvisoryRepository
import kotlinx.coroutines.launch

class LabourActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLabourBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLabourBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            try {
                val workers = repository.getLabourList()
                displayWorkers(workers)
            } catch (e: Exception) {
                binding.tvWorkers.text = "Could not load workers"
            }
        }
    }

    private fun displayWorkers(workers: List<Farmer>) {
        val sb = StringBuilder()
        workers.forEach { w ->
            sb.append("Name: ${w.name}\n")
            sb.append("Skill: ${w.specialization}\n")
            sb.append("Wage: Rs. ${w.dailyWage}/day\n")
            sb.append("Phone: ${w.phone}\n\n")
        }
        binding.tvWorkers.text = sb.toString()

        if (workers.isNotEmpty()) {
            binding.btnCall.setOnClickListener {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${workers[0].phone}"))
                startActivity(intent)
            }
        }rBinding
import com.krishisahay.models.Farmer
import com.krishisahay.repository.AdvisoryRepository
import kotlinx.coroutines.launch

class LabourActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLabourBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLabourBinding.inflate(layoutInflater)
        setContentView(binding.root)

        lifecycleScope.launch {
            try {
                val workers = repository.getLabourList()
                displayWorkers(workers)
            } catch (e: Exception) {
                binding.tvWorkers.text = "Could not load workers"
            }
        }
    }

    private fun displayWorkers(workers: List<Farmer>) {
        val sb = StringBuilder()
        workers.forEach { w ->
            sb.append("Name: ${w.name}\n")
            sb.append("Skill: ${w.specialization}\n")
            sb.append("Wage: Rs. ${w.dailyWage}/day\n")
            sb.append("Phone: ${w.phone}\n\n")
        }
        binding.tvWorkers.text = sb.toString()

        if (workers.isNotEmpty()) {
            binding.btnCall.setOnClickListener {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${workers[0].phone}"))
                startActivity(intent)
            }
        }
    }
}
