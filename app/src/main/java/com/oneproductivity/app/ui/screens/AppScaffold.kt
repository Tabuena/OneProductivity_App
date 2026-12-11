package com.oneproductivity.app.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.Alarm
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Receipt
import androidx.compose.material.icons.outlined.Savings
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.oneproductivity.app.ui.screens.alarm.AlarmScreen
import com.oneproductivity.app.ui.screens.budget.BudgetScreen
import com.oneproductivity.app.ui.screens.expense.ExpenseScreen
import com.oneproductivity.app.ui.screens.habit.HabitScreen
import com.oneproductivity.app.ui.screens.savings.SavingsScreen
import com.oneproductivity.app.ui.theme.AppTheme

enum class Dest(val label: String, val icon: ImageVector) {
    ALARM("Alarm", Icons.Outlined.Alarm),
    BUDGET("Budget", Icons.Outlined.AccountBalanceWallet),
    EXPENSE("Expense", Icons.Outlined.Receipt),
    SAVINGS("Savings", Icons.Outlined.Savings),
    HABITS("Habits", Icons.Outlined.CheckCircle),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(
    currentTheme: AppTheme,
    onThemeChange: (AppTheme) -> Unit
) {
    var dest by rememberSaveable { mutableStateOf(Dest.ALARM) }
    var showThemeSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(dest.label) },
                actions = {
                    TextButton(onClick = { showThemeSheet = true }) { Text("Theme") }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 0.dp
            ) {
                Dest.entries.forEach { d ->
                    NavigationBarItem(
                        selected = dest == d,
                        onClick = { dest = d },
                        icon = { Icon(d.icon, contentDescription = d.label) },
                        label = { Text(d.label) }
                    )
                }
            }
        }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (dest) {
                Dest.ALARM   -> AlarmScreen()
                Dest.BUDGET  -> BudgetScreen()
                Dest.EXPENSE -> ExpenseScreen()
                Dest.SAVINGS -> SavingsScreen()
                Dest.HABITS  -> HabitScreen()
            }
        }
    }

    if (showThemeSheet) {
        ModalBottomSheet(
            onDismissRequest = { showThemeSheet = false },
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(Modifier.padding(24.dp)) {
                Text("Appearance", style = MaterialTheme.typography.titleLarge)
                Spacer(Modifier.height(16.dp))
                AppTheme.entries.forEach { t ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        RadioButton(
                            selected = currentTheme == t,
                            onClick = {
                                onThemeChange(t)
                                showThemeSheet = false
                            }
                        )
                        Text(
                            text = t.name.lowercase().replaceFirstChar { it.uppercase() },
                            modifier = Modifier.padding(start = 12.dp, top = 12.dp)
                        )
                    }
                }
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}
