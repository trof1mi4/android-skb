package com.example.myapplication.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.myapplication.R

class ClientDetailFragment : Fragment() {

    private val viewModel: ClientDetailViewModel by viewModels {
        ClientDetailViewModelFactory()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_client_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val username = arguments?.getString("username") ?: return

        viewModel.loadClient(username)

        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is ClientDetailUiState.Loading -> {
                    view.findViewById<View>(R.id.progressBar).visibility = View.VISIBLE
                    view.findViewById<View>(R.id.contentLayout).visibility = View.GONE
                }
                is ClientDetailUiState.Success -> {
                    val client = state.client
                    view.findViewById<View>(R.id.progressBar).visibility = View.GONE
                    view.findViewById<View>(R.id.contentLayout).visibility = View.VISIBLE

                    view.findViewById<TextView>(R.id.tvAvatar).text =
                        client.username.firstOrNull()?.uppercaseChar()?.toString() ?: "?"

                    view.findViewById<TextView>(R.id.tvUsername).text = client.username

                    val tvOnline = view.findViewById<TextView>(R.id.tvOnline)
                    if (client.isOnline) {
                        tvOnline.text = "🟢 Онлайн"
                        tvOnline.setTextColor(0xFF2E7D32.toInt())
                    } else {
                        tvOnline.text = "⚫ Оффлайн"
                        tvOnline.setTextColor(0xFF757575.toInt())
                    }

                    view.findViewById<TextView>(R.id.tvProtocol).text = client.protocol

                    val expiryText = if (client.expiresAt == null) {
                        "Бессрочно"
                    } else {
                        val nowSeconds = System.currentTimeMillis() / 1000
                        val diffSeconds = client.expiresAt - nowSeconds
                        if (diffSeconds <= 0) {
                            "Подписка истекла"
                        } else {
                            val hours = diffSeconds / 3600
                            val days = hours / 24
                            if (days > 0) "$days дн. ($hours ч.)"
                            else "$hours ч."
                        }
                    }
                    view.findViewById<TextView>(R.id.tvExpiry).text = expiryText
                }
                is ClientDetailUiState.Error -> {
                    view.findViewById<TextView>(R.id.tvUsername).text = state.message
                }
            }
        }
    }
}