package com.example.a8130918_assignment2

import com.example.a8130918_assignment2.session.KeyValueStore
import com.example.a8130918_assignment2.session.SessionManager
import org.junit.Assert.*
import org.junit.Test

private class InMemoryStore : KeyValueStore {
    private val map = linkedMapOf<String, String>()
    override fun putString(key: String, value: String) { map[key] = value }
    override fun getString(key: String): String? = map[key]
    override fun remove(key: String): Boolean = map.remove(key) != null
}

class SessionManagerTest {

    @Test
    fun `saveToken then getToken returns value and isLoggedIn true before expiry`() {
        var time = 1_000L
        val clock = { time }
        val store = InMemoryStore()
        val sm = SessionManager(store, nowMillis = clock)

        sm.saveToken(token = "ABC", expiresInSeconds = 60)

        assertTrue(sm.isLoggedIn())
        assertEquals("ABC", sm.getToken())
    }

    @Test
    fun `token becomes invalid after expiry`() {
        var time = 1_000L
        val clock = { time }
        val store = InMemoryStore()
        val sm = SessionManager(store, nowMillis = clock)

        sm.saveToken(token = "ABC", expiresInSeconds = 1)
        assertTrue(sm.isLoggedIn())

        // advance past expiry (1 second -> 1000 ms)
        time += 1_100
        assertFalse(sm.isLoggedIn())
        assertNull(sm.getToken())
    }

    @Test
    fun `clear removes token and logged-in state`() {
        val store = InMemoryStore()
        val sm = SessionManager(store)

        sm.saveToken("XYZ", expiresInSeconds = 120)

        assertTrue(sm.isLoggedIn())
        assertEquals("XYZ", sm.getToken())

        sm.clear()

        assertFalse(sm.isLoggedIn())
        assertNull(sm.getToken())
    }
}