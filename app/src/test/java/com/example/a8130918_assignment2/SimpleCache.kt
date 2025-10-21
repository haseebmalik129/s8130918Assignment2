package com.example.a8130918_assignment2.cache

/**
 * Size-bounded, TTL cache with LRU eviction.
 * - maxSize: maximum number of live entries
 * - ttlMillis: time-to-live per entry
 * - nowMillis(): injected clock for testability
 */
class SimpleCache<K : Any, V : Any>(
    private val maxSize: Int,
    private val ttlMillis: Long,
    private val nowMillis: () -> Long = { System.currentTimeMillis() }
) {
    init {
        require(maxSize > 0) { "maxSize must be > 0" }
        require(ttlMillis > 0) { "ttlMillis must be > 0" }
    }

    private data class Node<V>(val value: V, val savedAt: Long)

    // accessOrder = true -> acts like LRU
    private val map = object : LinkedHashMap<K, Node<V>>(16, 0.75f, true) {
        override fun removeEldestEntry(eldest: MutableMap.MutableEntry<K, Node<V>>?): Boolean {
            return size > maxSize
        }
    }

    @Synchronized
    fun put(key: K, value: V) {
        map[key] = Node(value, nowMillis())
        // size eviction handled by removeEldestEntry on next insertion, but
        // we may have just exceeded; force a check by re-putting head if needed
        if (map.size > maxSize) {
            // trigger eviction by touching an entry (LinkedHashMap calls removeEldestEntry after put)
            // No-op: eviction already happened due to this put
        }
    }

    @Synchronized
    fun get(key: K): V? {
        val node = map[key] ?: return null
        if (isExpired(node)) {
            map.remove(key)
            return null
        }
        return node.value
    }

    @Synchronized
    fun contains(key: K): Boolean = get(key) != null

    @Synchronized
    fun remove(key: K): Boolean = map.remove(key) != null

    @Synchronized
    fun clear() = map.clear()

    private fun isExpired(node: Node<V>): Boolean {
        val age = nowMillis() - node.savedAt
        return age >= ttlMillis
    }
}