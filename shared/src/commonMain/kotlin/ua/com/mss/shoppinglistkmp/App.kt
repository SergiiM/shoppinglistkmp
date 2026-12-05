package ua.com.mss.shoppinglistkmp


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics

@Composable
fun App() {
    var newItemName by remember { mutableStateOf("") }
    var nextId by remember { mutableStateOf(1) }
    val shoppingItems = remember { mutableStateListOf<ShoppingItem>() }
    MaterialTheme {
        Column(
            modifier = Modifier.fillMaxSize().padding(56.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Мій список покупок",
                style = MaterialTheme.typography.headlineSmall)
            OutlinedTextField(
                value = newItemName,
                onValueChange = { newItemName = it },
                label = { Text("Назва товару") },
                modifier = Modifier.fillMaxWidth().testTag("item-input")
            )
            Button(
                onClick = {
                    val name = newItemName.trim()
                    if (name.isNotEmpty()) {
                        shoppingItems.add(ShoppingItem(nextId, name))
                        nextId++
                        newItemName = ""
                    }
                },
                modifier = Modifier.fillMaxWidth().testTag("add-item")
            ) { Text("Додати товар") }
            Text("Усього: ${shoppingItems.size} | " + "Придбано: ${shoppingItems.count { it.isBought }}", modifier = Modifier.testTag("items-counter"))
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(shoppingItems, key = { it.id }) { item ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = item.isBought,
                                onCheckedChange = { checked ->
                                    val index = shoppingItems.indexOfFirst {
                                        it.id == item.id
                                    }
                                    if (index >= 0) {
                                        shoppingItems[index] =
                                            item.copy(isBought = checked)
                                    }
                                },
                                modifier = Modifier.testTag("bought-checkbox-${item.id}").semantics { contentDescription = "Позначити ${item.name} як придбаний" }
                            )
                            Text(item.name, modifier = Modifier.weight(1f))
                            TextButton(
                                onClick = {
                                    shoppingItems.removeAll { it.id == item.id }
                                },
                                modifier = Modifier.testTag("delete-item-${item.id}")
                            ) { Text("Видалити") }
                        }
                    }
                }
            }
        }
    }
}
