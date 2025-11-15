package com.example.homework20lesson

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.view.LayoutInflater
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homework20lesson.databinding.ActivityMainBinding
import com.example.homework20lesson.databinding.ItemLayoutBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: MyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupButtons()
        updateEmptyState()
    }

    private fun setupRecyclerView() {
        adapter = MyAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun setupButtons() {

        binding.addButton.setOnClickListener {
            adapter.addItem()
            updateEmptyState()
        }

        // Пусть будет еще кнопка удаления
        binding.removeButton.setOnClickListener {
            adapter.removeLastItem()
            updateEmptyState()
        }
    }

    private fun updateEmptyState() {
        if (adapter.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.emptyView.visibility = View.VISIBLE
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.emptyView.visibility = View.GONE
        }
    }
}

class MyAdapter : RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    private val items = mutableListOf<String>()

    class ViewHolder(val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.textView.text = items[position]
    }

    override fun getItemCount() = items.size

    fun addItem() {
        // Чтобы список всегда был по порядку
        items.add("Элемент ${items.size + 1}")
        notifyItemInserted(items.size - 1)
    }

    fun removeLastItem() {
        if (items.isNotEmpty()) {
            val position = items.size - 1
            items.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun isEmpty() = items.isEmpty()
}