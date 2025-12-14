package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch

class FragmentList : Fragment() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: Adapter
    private val viewModel: NetViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_recycler_view, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        println("FragmentList: onViewCreated")

        initViews(view)
        setupRecyclerView()
        observeData()
    }

    private fun initViews(view: View) {
        recyclerView = view.findViewById(R.id.recyclerView)
    }

    private fun setupRecyclerView() {
        adapter = Adapter()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
        println("FragmentList: RecyclerView настроен")
    }

    private fun observeData() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.characters.collect { characters ->
                println("FragmentList: получено ${characters.size} персонажей")

                // Создаем список с заголовком и персонажами
                val newList = mutableListOf<RecyclerData>()
                newList.add(RecyclerData.Title("Characters"))
                characters.forEach { character ->
                    newList.add(RecyclerData.CharacterItem(character))
                }

                adapter.setItems(newList)

                // Отладочная информация
                if (characters.isNotEmpty()) {
                    characters.take(3).forEach { character ->
                        println("Персонаж: ${character.name}")
                    }
                }
            }
        }
    }
}