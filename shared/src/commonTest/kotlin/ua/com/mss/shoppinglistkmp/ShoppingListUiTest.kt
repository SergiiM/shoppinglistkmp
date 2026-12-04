package ua.com.mss.shoppinglistkmp

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import kotlin.test.Test

/**
 * UI-тести спільного Compose-інтерфейсу.
 * Ці самі тести можуть виконуватися для підтримуваних KMP-платформ.
 */
class ShoppingListUiTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun userCanAddAnItem() = runComposeUiTest {
        setContent { App() }

        // Імітуємо введення назви товару та натискання кнопки.
        onNodeWithTag("item-input").performTextInput("Молоко")
        onNodeWithTag("add-item").performClick()

        // Перевіряємо, що товар з'явився, а лічильник оновився.
        onNodeWithText("Молоко").assertExists()
        onNodeWithTag("items-counter")
            .assertTextEquals("Усього: 1 | Придбано: 0")
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun userCanMarkAnItemAsBought() = runComposeUiTest {
        setContent { App() }

        // Спочатку додаємо товар.
        onNodeWithTag("item-input").performTextInput("Хліб")
        onNodeWithTag("add-item").performClick()

        // У першого товару id = 1; натискаємо його checkbox.
        onNodeWithTag("bought-checkbox-1").performClick()

        // Перевіряємо, що кількість придбаних товарів стала 1.
        onNodeWithTag("items-counter")
            .assertTextEquals("Усього: 1 | Придбано: 1")
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun userCanDeleteAnItem() = runComposeUiTest {
        setContent { App() }

        // Додаємо товар, потім видаляємо його.
        onNodeWithTag("item-input").performTextInput("Яблука")
        onNodeWithTag("add-item").performClick()
        onNodeWithTag("delete-item-1").performClick()

        // Перевіряємо, що рядок зник, а обидва лічильники дорівнюють нулю.
        onNodeWithText("Яблука").assertDoesNotExist()
        onNodeWithTag("items-counter")
            .assertTextEquals("Усього: 0 | Придбано: 0")
    }
}
