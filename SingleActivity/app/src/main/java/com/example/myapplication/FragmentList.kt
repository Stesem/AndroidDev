package com.example.myapplication

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FragmentList : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: Adapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_recycler_view, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initViews(view)
        setupRecyclerView()
        loadData()
    }

    private fun initViews(view: View) {
        recyclerView = view.findViewById(R.id.recyclerView)
    }

    private fun setupRecyclerView() {
        adapter = Adapter()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        recyclerView.addItemDecoration(
            DividerItemDecoration(requireContext(), LinearLayoutManager.VERTICAL)
        )
    }

    private fun loadData() {
        val items = listOf(
            Item(
                title = "Android Developer",
                subtitle = "Разработчик мобильных приложений",
                image = android.R.drawable.ic_dialog_email
            ),
            Item(
                title = "UX Designer",
                subtitle = "Дизайнер пользовательских интерфейсов",
                image = android.R.drawable.ic_dialog_info
            ),
            Item(
                title = "Product Manager",
                subtitle = "Менеджер продукта",
                image = android.R.drawable.ic_dialog_map
            ),
            Item(
                title = "QA Engineer",
                subtitle = "Инженер по тестированию",
                image = android.R.drawable.ic_dialog_alert
            ),
            Item(
                title = "Backend Developer",
                subtitle = "Серверный разработчик",
                image = android.R.drawable.ic_dialog_dialer
            ),
            Item(
                title = "Data Scientist",
                subtitle = "Специалист по данным",
                image = android.R.drawable.ic_dialog_email
            ),
            Item(
                title = "DevOps Engineer",
                subtitle = "Инженер по инфраструктуре",
                image = android.R.drawable.ic_dialog_info
            ),
            Item(
                title = "Frontend Developer",
                subtitle = "Веб-разработчик",
                image = android.R.drawable.ic_dialog_map
            )
        )

        adapter.setItems(items)
    }
}