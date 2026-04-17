package com.krishisahay.activities

import android.os.Bundle
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.krishisahay.api.ApiClient
import com.krishisahay.databinding.ActivityMarketBinding
import com.krishisahay.models.Crop
import com.krishisahay.repository.AdvisoryRepository
import kotlinx.coroutines.launch

class MarketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMarketBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }
    private var allCrops = listOf<Crop>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadCropPrices()
        setupSearch()
    }

    private fun loadCropPrices() {
        lifecycleScope.launch {
            try {
                allCrops = repository.getCropPrices()
                displayCrops(allCrops)
            } catch (e: Exception) {
                binding.tvStatus.text = "Failed to load prices"
            }
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = true
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtered = allCrops.filter {
                    it.name.contains(newText ?: "", ignoreCase = true)
                }
                displayCrops(filtered)
                return true
            }
        })
    }

    private fun displayCrops(crops: List<Crop>) {
        val text = crops.joinToString("\n") {
            "${it.name}: Rs. ${it.minPrice} - Rs. ${it.maxPrice} / quintal"
        }
        binding.tvCropList.text = text.ifEmpty { "No results" }
import com.krishisahay.repository.AdvisoryRepository
import kotlinx.coroutines.launch

class MarketActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMarketBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }
    private var allCrops = listOf<Crop>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMarketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadCropPrices()
        setupSearch()
    }

    private fun loadCropPrices() {
        lifecycleScope.launch {
            try {
                allCrops = repository.getCropPrices()
                displayCrops(allCrops)
            } catch (e: Exception) {
                binding.tvStatus.text = "Failed to load prices"
            }
        }
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = true
            override fun onQueryTextChange(newText: String?): Boolean {
                val filtered = allCrops.filter {
                    it.name.contains(newText ?: "", ignoreCase = true)
                }
                displayCrops(filtered)
                return true
            }
        })
    }

    private fun displayCrops(crops: List<Crop>) {
        val text = crops.joinToString("\n") {
            "${it.name}: Rs. ${it.minPrice} - Rs. ${it.maxPrice} / quintal"
        }
        binding.tvCropList.text = text.ifEmpty { "No results" }
    }
}
