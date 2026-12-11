package com.oneproductivity.app.ui.screens.alarm

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.oneproductivity.app.ui.components.OneCard
import com.oneproductivity.app.ui.components.OneEmptyTile
import com.oneproductivity.app.ui.components.OneHeader

@Composable
fun AlarmScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { OneHeader("Alarm", "Wake up on time — Phase 1 UI") }
        item { OneCard { Text("No alarms yet. Phase 2 adds scheduling.") } }
        item { OneEmptyTile("Alarm list coming soon") }
    }
}
