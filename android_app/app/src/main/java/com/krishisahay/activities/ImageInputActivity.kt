package com.krishisahay.activities

import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.krishisahay.api.ApiClient
import com.krishisahay.databinding.ActivityImageBinding
import com.krishisahay.repository.AdvisoryRepository
import com.krishisahay.utils.ImageUtils
import kotlinx.coroutines.launch

class ImageInputActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }
    private var selectedBitmap: Bitmap? = null

    private val galleryLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedBitmap = MediaStore.Images.Media.getBitmap(contentResolver, it)
            binding.ivCropImage.setImageBitmap(selectedBitmap)
        }
    }

    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let {
            selectedBitmap = it
            binding.ivCropImage.setImageBitmap(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCamera.setOnClickListener { cameraLauncher.launch(null) }
        binding.btnGallery.setOnClickListener { galleryLauncher.launch("image/*") }

        binding.btnAnalyze.setOnClickListener {
            val bmp = selectedBitmap ?: return@setOnClickListener
            val base64 = ImageUtils.bitmapToBase64(bmp)

            binding.tvResult.text = "Analyzing..."

            lifecycleScope.launch {
                try {
                    val result = repository.detectDisease(base64)
                    binding.tvResult.text = """
                        Disease: ${result.disease}
                        Treatment: ${result.treatment}
                        Fertilizer: ${result.fertilizer}
                        Irrigation: ${result.irrigation}
                    """.trimIndent()
                } catch (e: Exception) {
                    binding.tvResult.text = "Error: ${e.message}"
                }
            }
        }
import com.krishisahay.api.ApiClient
import com.krishisahay.databinding.ActivityImageBinding
import com.krishisahay.repository.AdvisoryRepository
import com.krishisahay.utils.ImageUtils
import kotlinx.coroutines.launch

class ImageInputActivity : AppCompatActivity() {

    private lateinit var binding: ActivityImageBinding
    private val repository by lazy { AdvisoryRepository(ApiClient.service) }
    private var selectedBitmap: Bitmap? = null

    private val galleryLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            selectedBitmap = MediaStore.Images.Media.getBitmap(contentResolver, it)
            binding.ivCropImage.setImageBitmap(selectedBitmap)
        }
    }

    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let {
            selectedBitmap = it
            binding.ivCropImage.setImageBitmap(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCamera.setOnClickListener { cameraLauncher.launch(null) }
        binding.btnGallery.setOnClickListener { galleryLauncher.launch("image/*") }

        binding.btnAnalyze.setOnClickListener {
            val bmp = selectedBitmap ?: return@setOnClickListener
            val base64 = ImageUtils.bitmapToBase64(bmp)

            binding.tvResult.text = "Analyzing..."

            lifecycleScope.launch {
                try {
                    val result = repository.detectDisease(base64)
                    binding.tvResult.text = """
                        Disease: ${result.disease}
                        Treatment: ${result.treatment}
                        Fertilizer: ${result.fertilizer}
                        Irrigation: ${result.irrigation}
                    """.trimIndent()
                } catch (e: Exception) {
                    binding.tvResult.text = "Error: ${e.message}"
                }
            }
        }
    }
}
