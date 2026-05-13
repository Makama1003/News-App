package com.example.newsapp.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsapp.databinding.ActivityMainBinding
import com.example.newsapp.viewmodel.NewsViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: NewsViewModel by viewModels()

    private lateinit var adapter: NewsAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = NewsAdapter(emptyList())

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        binding.recyclerView.adapter = adapter

        viewModel.fetchNews("business")

        viewModel.newsList.observe(this) {

            adapter.updateNews(it)
        }

        binding.btnBusiness.setOnClickListener {
            viewModel.fetchNews("business")
        }

        binding.btnSports.setOnClickListener {
            viewModel.fetchNews("sports")
        }

        binding.btnTechnology.setOnClickListener {
            viewModel.fetchNews("technology")
        }
    }
}