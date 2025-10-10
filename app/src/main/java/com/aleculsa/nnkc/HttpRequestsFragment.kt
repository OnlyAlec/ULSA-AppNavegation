package com.aleculsa.nnkc

import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.aleculsa.nnkc.databinding.FragmentHttpRequestsBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject

class HttpRequestsFragment : Fragment() {

    private var _binding: FragmentHttpRequestsBinding? = null
    private val binding get() = _binding!!
    private val client = OkHttpClient()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHttpRequestsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.refreshButton.setOnClickListener {
            fetchData()
        }

        // Auto-fetch on load
        fetchData()
    }

    private fun fetchData() {
        binding.progressBar.visibility = View.VISIBLE
        binding.contentLayout.visibility = View.GONE
        binding.errorTextView.visibility = View.GONE

        lifecycleScope.launch {
            try {
                // Fetch text from API
                val text = withContext(Dispatchers.IO) {
                    val request = Request.Builder()
                        .url("http://monsterballgo.com/api/datoperturbador")
                        .build()

                    client.newCall(request).execute().use { response ->
                        if (!response.isSuccessful) throw Exception("Error en petición: ${response.code}")
                        val jsonResponse = JSONObject(response.body?.string() ?: "{}")
                        jsonResponse.optString("text", "No text found")
                    }
                }

                // Fetch image from API
                val bitmap = withContext(Dispatchers.IO) {
                    val request = Request.Builder()
                        .url("https://cataas.com/cat")
                        .build()

                    client.newCall(request).execute().use { response ->
                        if (!response.isSuccessful) throw Exception("Error en petición de imagen: ${response.code}")
                        val inputStream = response.body?.byteStream()
                        BitmapFactory.decodeStream(inputStream)
                    }
                }

                // Update UI on main thread
                binding.progressBar.visibility = View.GONE
                binding.contentLayout.visibility = View.VISIBLE
                binding.datoTextView.text = text
                binding.catImageView.setImageBitmap(bitmap)

            } catch (e: Exception) {
                binding.progressBar.visibility = View.GONE
                binding.errorTextView.visibility = View.VISIBLE
                binding.errorTextView.text = "Error: ${e.message}"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
