package dev.jmbishop.usad.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Composable
fun <T> ExpandableListComponent(
    items: List<T>,
    modifier: Modifier = Modifier,
    initialItemLimit: Int = 5,
    itemKey: ((T) -> Any)? = null,
    verticalSpace: Dp = 16.dp,
    textStyle: TextStyle = MaterialTheme.typography.bodySmall,
    itemContent: @Composable (T, Int, Boolean) -> Unit,
) {
    var isExpanded by remember(items) {
        mutableStateOf(false)
    }

    val visibleItems = if (isExpanded) {
        items
    } else {
        items.take(initialItemLimit)
    }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(verticalSpace)
    ) {
        visibleItems.forEachIndexed { index, item ->
            key(itemKey?.invoke(item) ?: item.hashCode()) {
                itemContent(
                    item,
                    index,
                    index == visibleItems.lastIndex
                )
            }
        }

        if (items.size > initialItemLimit) {
            UsadButton(
                modifier = Modifier.fillMaxWidth(),
                text = if (isExpanded) "Show less" else "See all",
                textStyle = textStyle,
                type = UsadButtonType.TEXT,
                showRipple = false,
                trailingIcon = {
                    Icon(
                        imageVector = if (isExpanded) {
                            Icons.Default.ExpandLess
                        } else {
                            Icons.Default.ExpandMore
                        },
                        contentDescription = null
                    )
                },
                onClick = {
                    isExpanded = !isExpanded
                },
            )
        }
    }
}