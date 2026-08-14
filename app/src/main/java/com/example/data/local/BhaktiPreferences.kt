package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "bhakti_darshan_prefs")

class BhaktiPreferences(private val context: Context) {

    private val KEY_FAVORITES = stringSetPreferencesKey("favorite_ids")
    private val KEY_MALA_COUNT = intPreferencesKey("current_mala_count")
    private val KEY_TOTAL_ROUNDS = intPreferencesKey("total_rounds_completed")
    private val KEY_FONT_SIZE_DELTA = intPreferencesKey("font_size_delta")

    val favoriteIdsFlow: Flow<Set<String>> = context.dataStore.data.map { prefs ->
        prefs[KEY_FAVORITES] ?: emptySet()
    }

    val malaCountFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[KEY_MALA_COUNT] ?: 0
    }

    val totalRoundsFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[KEY_TOTAL_ROUNDS] ?: 0
    }

    val fontSizeDeltaFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[KEY_FONT_SIZE_DELTA] ?: 0
    }

    suspend fun toggleFavorite(id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[KEY_FAVORITES]?.toMutableSet() ?: mutableSetOf()
            if (current.contains(id)) {
                current.remove(id)
            } else {
                current.add(id)
            }
            prefs[KEY_FAVORITES] = current
        }
    }

    suspend fun updateMalaCount(count: Int, totalRounds: Int) {
        context.dataStore.edit { prefs ->
            prefs[KEY_MALA_COUNT] = count
            prefs[KEY_TOTAL_ROUNDS] = totalRounds
        }
    }

    suspend fun resetMala() {
        context.dataStore.edit { prefs ->
            prefs[KEY_MALA_COUNT] = 0
        }
    }

    suspend fun setFontSizeDelta(delta: Int) {
        context.dataStore.edit { prefs ->
            prefs[KEY_FONT_SIZE_DELTA] = delta
        }
    }
}
