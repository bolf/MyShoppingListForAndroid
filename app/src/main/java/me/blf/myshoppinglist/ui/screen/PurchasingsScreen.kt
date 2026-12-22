package me.blf.myshoppinglist.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import me.blf.myshoppinglist.model.toShortDisplayDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchasingsScreen(viewModel: PurchasingListViewModel = viewModel(factory = PurchasingListViewModel.factory)) {
    val uiState by viewModel.state.collectAsStateWithLifecycle()
    Scaffold(topBar = { TopAppBar(title = { Text("Покупки") }) }) { innerPadding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            items(uiState.purchasingList, key = { it.id }) { purchasing ->
                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = purchasing.store.name,
                        fontSize = 16.sp,
                        modifier = Modifier.alignByBaseline().weight(2f),
                        color = if (purchasing.done) Color(0xFF2E7D32) else Color.Gray
                    )
                    Text(
                        text = purchasing.itemsCount.toString(),
                        fontSize = 16.sp,
                        modifier = Modifier.alignByBaseline().weight(0.5f),
                        color = if (purchasing.done) Color(0xFF2E7D32) else Color.Gray
                    )
                    Text(
                        text = purchasing.effectiveTotal.toString(),
                        fontSize = 16.sp,
                        modifier = Modifier.alignByBaseline().weight(1f),
                        color = if (purchasing.done) Color(0xFF2E7D32) else Color.Gray
                    )
                    Text(
                        text = purchasing.date.toShortDisplayDate(),
                        fontSize = 16.sp,
                        modifier = Modifier.alignByBaseline().weight(1f),
                        color = if (purchasing.done) Color(0xFF2E7D32) else Color.Gray,
                        maxLines = 1,
                        softWrap = false
                    )
                }
            }
        }
    }
}