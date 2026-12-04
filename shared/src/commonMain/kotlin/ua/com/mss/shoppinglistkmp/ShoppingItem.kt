package ua.com.mss.shoppinglistkmp

data class ShoppingItem(
    val id: Int,
    val name: String,
    val isBought: Boolean = false
)