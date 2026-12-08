package com.example.ternakku.utils

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "ternakku_session"
)

class TokenManager(private val context: Context) {

    companion object {
        private val TOKEN_KEY =
            stringPreferencesKey("jwt_token")

        private val USERNAME_KEY =
            stringPreferencesKey("username")

        private val EMAIL_KEY =
            stringPreferencesKey("email")
    }

    val tokenFlow: Flow<String?> =
        context.dataStore.data.map { preferences ->
            preferences[TOKEN_KEY]
        }

    val usernameFlow: Flow<String?> =
        context.dataStore.data.map { preferences ->
            preferences[USERNAME_KEY]
        }

    val emailFlow: Flow<String?> =
        context.dataStore.data.map { preferences ->
            preferences[EMAIL_KEY]
        }

    suspend fun saveSession(
        token: String,
        username: String,
        email: String
    ) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
            preferences[USERNAME_KEY] = username
            preferences[EMAIL_KEY] = email
        }
    }

    suspend fun getToken(): String? {
        return tokenFlow.first()
    }

    suspend fun clearSession() {
        context.dataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
            preferences.remove(USERNAME_KEY)
            preferences.remove(EMAIL_KEY)
        }
    }
}