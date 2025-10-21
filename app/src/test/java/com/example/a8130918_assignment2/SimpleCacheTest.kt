package com.example.a8130918_assignment2

import com.example.a8130918_assignment2.cache.SimpleCache
import org.junit.Assert.*
import org.junit.Test

class SimpleCacheTest {

    @Test
    fun `put then get within TTL returns value`() {
        var t = 1_000L
        val clock = { t }
        val cache = SimpleCache<String, String>(maxSize = 3, ttlMillis = 5_000, nowMillis = clock)

        cache.put("k", "v")
        assertTrue(cache.contains("k"))
        assertEquals("v", cache.get("k"))
    }

    @Test
    fun `entry expires after TTL and is not returned`() {
        var t = 1_000L
        val clock = { t }
        val cache = SimpleCache<String, String>(maxSize = 3, ttlMillis = 1_000, nowMillis = clock)

        cache.put("k", "v")
        assertEquals("v", cache.get("k"))

        // advance beyond TTL
        t += 1_100
        assertNull(cache.get("k"))
        assertFalse(cache.contains("k"))
    }

    @Test
    fun `LRU eviction removes least recently used when exceeding capacity`() {
        var t = 1_000L
        val clock = { t }
        val cache = SimpleCache<String, String>(maxSize = 2, ttlMillis = 10_000, nowMillis = clock)

        cache.put("a", "A")  // order: a
        cache.put("b", "B")  // order: a, b

        // touch 'a' so 'b' becomes LRU
        assertEquals("A", cache.get("a"))  // order becomes: b, a

        cache.put("c", "C")  // exceeds capacity; LRU ('b') should be evicted

        assertNull("b should be evicted (LRU)", cache.get("b"))
        assertEquals("A", cache.get("a"))
        assertEquals("C", cache.get("c"))
    }
}