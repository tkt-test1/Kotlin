// LRUCache.kt
//
// 概要:
//   - LRUキャッシュの実装サンプル
//   - 使用頻度の低いデータを自動的に削除するキャッシュ構造
//
// 実装機能:
//   - get(key): 値を取得し、使用順序を更新
//   - put(key, value): 新しい値を追加し、容量を超えた場合は最も古い要素を削除
//
// 使用例:
//   val cache = LRUCache<Int, String>(2)
//   cache.put(1, "A")
//   cache.put(2, "B")
//   println(cache.get(1)) // "A"
//   cache.put(3, "C")     // 2 が削除される
//   println(cache.get(2)) // null

class LRUCache<K, V>(private val capacity: Int) {
    private val map = LinkedHashMap<K, V>(capacity, 0.75f, true)

    fun get(key: K): V? {
        return map[key]
    }

    fun put(key: K, value: V) {
        if (map.size >= capacity && !map.containsKey(key)) {
            val eldestKey = map.entries.iterator().next().key
            map.remove(eldestKey)
        }
        map[key] = value
    }

    fun printCache() {
        println(map)
    }
}

fun main() {
    val cache = LRUCache<Int, String>(2)
    cache.put(1, "A")
    cache.put(2, "B")
    println("Cache after 2 inserts:")
    cache.printCache()

    cache.get(1)
    cache.put(3, "C") // 2 が削除される

    println("Cache after accessing 1 and inserting 3:")
    cache.printCache()
}
