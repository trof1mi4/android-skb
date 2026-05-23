package com.example.myapplication.ui.filter

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication.cache.FilterBadgeCache
import com.example.myapplication.data.preferences.FilterPreferences
import com.example.myapplication.data.preferences.FilterSettings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FilterViewModel @Inject constructor(
    private val prefs: FilterPreferences,
    private val badgeCache: FilterBadgeCache
) : ViewModel() {

    val settings: LiveData<FilterSettings> = prefs.filterSettings.asLiveData()

    fun save(onlineOnly: Boolean, expiresInDays: Int?, noExpiry: Boolean) {
        viewModelScope.launch {
            val s = FilterSettings(onlineOnly, expiresInDays, noExpiry)
            prefs.save(s)
            badgeCache.hasBadge = onlineOnly || expiresInDays != null || noExpiry
        }
    }

    fun reset() {
        viewModelScope.launch {
            prefs.save(FilterSettings())
            badgeCache.hasBadge = false
        }
    }
}