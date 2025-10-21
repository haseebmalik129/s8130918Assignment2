package com.example.a8130918_assignment2.session

interface KeyValueStore {
    fun putString(key: String, value: String)
    fun getString(key: String): String?
    fun remove(key: String): Boolean
}

class SessionManager(
    private val store: KeyValueStore,
    private val nowMillis: () -> Long = { System.currentTimeMillis() }
) {
    private val TOKEN_KEY = "auth_token"
    private val EXPIRY_KEY = "auth_token_expiry" // millis since epoch, stored as string

    fun saveToken(token: String, expiresInSeconds: Long) {
        val expiryAt = nowMillis() + expiresInSeconds * 1000
        store.putString(TOKEN_KEY, token)
        store.putString(EXPIRY_KEY, expiryAt.toString())
    }

    fun getToken(): String? {
        if (!isLoggedIn()) return null
        return store.getString(TOKEN_KEY)
    }

    fun isLoggedIn(): Boolean {
        val expiryRaw = store.getString(EXPIRY_KEY) ?: return false
        val expiry = expiryRaw.toLongOrNull() ?: return false
        if (nowMillis() >= expiry) return false
        return store.getString(TOKEN_KEY).isNullOrEmpty().not()
    }

    fun clear() {
        store.remove(TOKEN_KEY)
        store.remove(EXPIRY_KEY)
    }
}