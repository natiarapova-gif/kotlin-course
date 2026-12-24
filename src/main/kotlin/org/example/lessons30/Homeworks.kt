package org.example.lessons30

class InventoryManager(private val capacity: Int) {

    private val items = mutableMapOf<String, Int>()

    /**
     * Возвращает количество инвентаря. Если наименования нет, возвращает 0.
     */
    fun getItemCount(itemName: String): Int = items[itemName] ?: 0

    /**
     * Добавляет инвентарь к существующему.
     * @throws IllegalStateException если суммарное количество превысит capacity
     * @throws IllegalArgumentException если quantity <= 0
     */
    fun addItem(itemName: String, quantity: Int) {
        require(quantity > 0) { "Количество должно быть положительным" }
        checkCapacity(quantity)
        items[itemName] = (items[itemName] ?: 0) + quantity
    }

    /**
     * Удаляет инвентарь.
     * @return true если удаление произошло, false если невозможно
     *   (нет наименования или запрошено больше, чем есть)
     */
    fun removeItem(itemName: String, quantity: Int): Boolean {
        require(quantity > 0) { "Количество должно быть положительным" }
        val current = items[itemName] ?: return false
        if (quantity > current) return false
        val remaining = current - quantity
        if (remaining == 0) items.remove(itemName) else items[itemName] = remaining
        return true
    }

    private fun checkCapacity(itemsForAdding: Int) {
        check(capacity - items.values.sum() >= itemsForAdding) {
            "Количество инвентаря не должно превышать $capacity единиц"
        }
    }
}