package com.example.myapplication.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "filter_prefs")

data class FilterSettings(
    val onlineOnly: Boolean = false,
    val expiresInDays: Int? = null,
    val noExpiry: Boolean = false
)

class FilterPreferences(private val context: Context) {

    companion object {
        private val KEY_ONLINE_ONLY   = booleanPreferencesKey("online_only")
        private val KEY_EXPIRES_DAYS  = intPreferencesKey("expires_days")
        private val KEY_HAS_DAYS      = booleanPreferencesKey("has_expires_days")
        private val KEY_NO_EXPIRY     = booleanPreferencesKey("no_expiry")
    }

    val filterSettings: Flow<FilterSettings> = context.dataStore.data.map { prefs ->
        FilterSettings(
            onlineOnly    = prefs[KEY_ONLINE_ONLY]  ?: false,
            expiresInDays = if (prefs[KEY_HAS_DAYS] == true) prefs[KEY_EXPIRES_DAYS] else null,
            noExpiry      = prefs[KEY_NO_EXPIRY]    ?: false
        )
    }

    suspend fun save(settings: FilterSettings) {
        context.dataStore.edit { prefs ->
            prefs[KEY_ONLINE_ONLY]  = settings.onlineOnly
            prefs[KEY_HAS_DAYS]     = settings.expiresInDays != null
            prefs[KEY_EXPIRES_DAYS] = settings.expiresInDays ?: 0
            prefs[KEY_NO_EXPIRY]    = settings.noExpiry
        }
    }
}