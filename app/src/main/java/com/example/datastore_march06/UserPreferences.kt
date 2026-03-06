package com.example.datastore_march06

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

// Property delegate to create a single DataStore instance across the app
private val Context.dataStore by preferencesDataStore(name = "user_settings")

class UserPreferences(private val context: Context) {

    companion object {
        // The unique key used to identify our data in the storage file
        val USER_NAME_KEY = stringPreferencesKey("user_name")
    }

    // A Flow that emits the latest value from DataStore.
    // If the file is empty, it returns "No Name Saved".
    val userNameFlow: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[USER_NAME_KEY] ?: "No Name Saved"
    }

    // A suspend function to write data.
    // Must be called from a CoroutineScope.
    suspend fun saveUserName(name: String) {
        context.dataStore.edit { preferences ->
            preferences[USER_NAME_KEY] = name
        }
    }

    // Fetch the latest value once.
    suspend fun getSavedNameOnce(): String {
        return userNameFlow.first()
    }
}
