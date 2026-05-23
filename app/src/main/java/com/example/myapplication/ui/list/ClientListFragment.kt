package com.example.myapplication.ui.list

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.*
import android.widget.*
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ClientListFragment : Fragment() {

    private val viewModel: ClientListViewModel by viewModels()
    private lateinit var adapter: ClientAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_client_list, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val progressBar  = view.findViewById<ProgressBar>(R.id.progressBar)
        val tvError      = view.findViewById<TextView>(R.id.tvError)
        val tvTotal      = view.findViewById<TextView>(R.id.tvTotal)
        val btnRetry     = view.findViewById<Button>(R.id.btnRetry)
        val errorLayout  = view.findViewById<View>(R.id.errorLayout)
        val etSearch     = view.findViewById<EditText>(R.id.etSearch)
        val btnFilter    = view.findViewById<ImageButton>(R.id.btnFilter)
        val badgeDot     = view.findViewById<View>(R.id.badgeDot)

        adapter = ClientAdapter { client ->
            findNavController().navigate(
                R.id.action_list_to_detail,
                bundleOf("username" to client.username)
            )
        }

        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter

        viewModel.hasBadge.observe(viewLifecycleOwner) { show ->
            badgeDot.visibility = if (show) View.VISIBLE else View.GONE
        }

        etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                viewModel.setSearch(s?.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        btnFilter.setOnClickListener {
            findNavController().navigate(R.id.action_list_to_filter)
        }

        btnRetry.setOnClickListener {
            viewModel.retry()
        }

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is UiState.Loading -> {
                    progressBar.visibility = View.VISIBLE
                    recyclerView.visibility = View.GONE
                    errorLayout.visibility = View.GONE
                }
                is UiState.NoInternet -> {
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.GONE
                    errorLayout.visibility = View.VISIBLE
                    tvError.text = "Нет подключения к интернету"
                }
                is UiState.Success -> {
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.VISIBLE
                    errorLayout.visibility = View.GONE
                    tvTotal.text = "Всего клиентов: ${state.total}"
                    adapter.submitList(state.clients)
                }
                is UiState.Error -> {
                    progressBar.visibility = View.GONE
                    recyclerView.visibility = View.GONE
                    errorLayout.visibility = View.VISIBLE
                    tvError.text = "Ошибка: ${state.message}"
                }
            }
        }
    }
}