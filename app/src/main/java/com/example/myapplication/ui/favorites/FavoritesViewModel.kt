package com.example.myapplication.ui.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import com.example.myapplication.data.db.FavoriteDao
import com.example.myapplication.domain.model.Client
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.map
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val dao: FavoriteDao
) : ViewModel() {

    val favorites = dao.getAllFavorites()
        .map { list ->
            list.map { e ->
                Client(
                    username   = e.username,
                    isOnline   = e.isOnline,
                    protocol   = e.protocol,
                    expiresAt  = e.expiresAt,
                    peersCount = e.peersCount
                )
            }
        }
        .asLiveData()
}