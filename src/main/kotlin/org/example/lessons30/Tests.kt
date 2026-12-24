package org.example.lessons30

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class InventoryManagerTest {

    private lateinit var manager: InventoryManager

    @BeforeEach
    fun setUp() {
        manager = InventoryManager(capacity = 100)
    }

    // ---------- getItemCount ----------

    @Nested
    @DisplayName("getItemCount")
    inner class GetItemCount {

        @Test
        fun `shouldReturnZeroWhenItemDoesNotExist`() {
            assertEquals(0, manager.getItemCount("nonexistent"))
        }

        @Test
        fun `shouldReturnCurrentQuantityWhenItemExists`() {
            manager.addItem("sword", 5)
            assertEquals(5, manager.getItemCount("sword"))
        }
    }

    // ---------- addItem ----------

    @Nested
    @DisplayName("addItem")
    inner class AddItem {

        @Test
        fun `shouldAddNewItem`() {
            manager.addItem("potion", 3)
            assertEquals(3, manager.getItemCount("potion"))
        }

        @Test
        fun `shouldAddToExistingItem`() {
            manager.addItem("potion", 3)
            manager.addItem("potion", 2)
            assertEquals(5, manager.getItemCount("potion"))
        }

        @Test
        fun `shouldThrowWhenCapacityExceeded`() {
            val ex = assertThrows<IllegalStateException> {
                manager.addItem("potion", 101)
            }
            assertTrue(ex.message!!.contains("100"))
        }

        @Test
        fun `shouldThrowWhenTotalExceedsCapacity`() {
            manager.addItem("potion", 60)
            assertThrows<IllegalStateException> {
                manager.addItem("sword", 50)   // 60 + 50 > 100
            }
        }

        @Test
        fun `shouldAllowAddingExactlyUpToCapacity`() {
            manager.addItem("potion", 100)
            assertEquals(100, manager.getItemCount("potion"))
        }

        @Test
        fun `shouldRejectNonPositiveQuantity`() {
            assertThrows<IllegalArgumentException> { manager.addItem("potion", 0) }
            assertThrows<IllegalArgumentException> { manager.addItem("potion", -5) }
        }
    }

    // ---------- removeItem ----------

    @Nested
    @DisplayName("removeItem")
    inner class RemoveItem {

        @Test
        fun `shouldReturnFalseWhenItemDoesNotExist`() {
            assertFalse(manager.removeItem("nonexistent", 1))
        }

        @Test
        fun `shouldReturnFalseWhenQuantityExceedsAvailable`() {
            manager.addItem("potion", 3)
            assertFalse(manager.removeItem("potion", 5))
            assertEquals(3, manager.getItemCount("potion"))  // не изменилось
        }

        @Test
        fun `shouldReturnTrueAndDecreaseQuantity`() {
            manager.addItem("potion", 5)
            assertTrue(manager.removeItem("potion", 2))
            assertEquals(3, manager.getItemCount("potion"))
        }

        @Test
        fun `shouldRemoveItemWhenQuantityEqualsAvailable`() {
            manager.addItem("potion", 5)
            assertTrue(manager.removeItem("potion", 5))
            assertEquals(0, manager.getItemCount("potion"))
        }

        @Test
        fun `shouldReturnFalseWhenItemAlreadyRemoved`() {
            manager.addItem("potion", 5)
            manager.removeItem("potion", 5)
            assertFalse(manager.removeItem("potion", 1))
        }

        @Test
        fun `shouldRejectNonPositiveQuantity`() {
            manager.addItem("potion", 5)
            assertThrows<IllegalArgumentException> { manager.removeItem("potion", 0) }
            assertThrows<IllegalArgumentException> { manager.removeItem("potion", -1) }
        }
    }

    // ---------- capacity ----------

    @Nested
    @DisplayName("capacity")
    inner class Capacity {

        @Test
        fun `shouldFreeSpaceAfterRemoval`() {
            manager.addItem("potion", 100)
            manager.removeItem("potion", 50)
            assertDoesNotThrow { manager.addItem("sword", 50) }
        }

        @Test
        fun `shouldNotAllowAddingBeyondCapacityAfterRemoval`() {
            manager.addItem("potion", 100)
            manager.removeItem("potion", 20)
            assertThrows<IllegalStateException> { manager.addItem("sword", 81) }
        }
    }
}