package com.example.appdespesaslarissa.ui.telas


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.appdespesaslarissa.model.Expense
import com.example.appdespesaslarissa.ui.utils.formatCurrency
import com.example.appdespesaslarissa.ui.utils.formatDate
import com.example.appdespesaslarissa.viewmodel.ExpenseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseScreen(viewModel: ExpenseViewModel) {
    // Coleta os estados do ViewModel
    val expenses by viewModel.allExpenses.collectAsState()
    val totalAmount by viewModel.totalExpenses.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Diário de Despesas") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            TotalHeader(totalAmount = totalAmount)
            Spacer(modifier = Modifier.height(16.dp))
            AddExpenseForm(onAddExpense = { descricao, valor, categoria ->
                viewModel.addExpense(descricao, valor, categoria)
            })
            Spacer(modifier = Modifier.height(16.dp))
            ExpenseList(expenses = expenses, onDeleteExpense = { expense ->
                viewModel.deleteExpense(expense)
            })
        }
    }
}

@Composable
fun TotalHeader(totalAmount: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Total de Despesas",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = formatCurrency(totalAmount),
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

@Composable
fun AddExpenseForm(onAddExpense: (String, Double, String) -> Unit) {
    var descricao by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }

    Column {
        OutlinedTextField(
            value = descricao,
            onValueChange = { descricao = it },
            label = { Text("Descrição") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = valor,
            onValueChange = { valor = it },
            label = { Text("Valor: ") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = categoria,
            onValueChange = { categoria = it },
            label = { Text("Categoria: ") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val valorDouble = valor.toDoubleOrNull()
                if (descricao.isNotBlank() && valorDouble != null && categoria.isNotBlank()) {
                    onAddExpense(descricao, valorDouble, categoria)
                    // Limpa os campos
                    descricao = ""
                    valor = ""
                    categoria = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Adicionar Despesa")
        }
    }
}

@Composable
fun ExpenseList(expenses: List<Expense>, onDeleteExpense: (Expense) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(expenses) { expense ->
            ExpenseItem(expense = expense, onDelete = { onDeleteExpense(expense) })
            Divider()
        }
    }
}

@Composable
fun ExpenseItem(expense: Expense, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = expense.descricao, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text(text = expense.categoria, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
                Text(text = formatDate(expense.data), style = MaterialTheme.typography.bodySmall)
            }
            Text(
                text = formatCurrency(expense.valor),
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Excluir Despesa")
            }
        }
    }
}