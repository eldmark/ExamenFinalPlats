package com.dmark123.examenplats.Data.Local


import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("user_preferences")

class PreferencesManager(private val context: Context) {

    companion object {
        private val LAST_SYNC_KEY = stringPreferencesKey("last_sync_timestamp")
    }

    val lastSyncTime: Flow<String?> = context.dataStore.data
        .map { prefs -> prefs[LAST_SYNC_KEY] }

    suspend fun saveLastSyncTime(time: String) {
        context.dataStore.edit { prefs ->
            prefs[LAST_SYNC_KEY] = time
        }
    }
}
