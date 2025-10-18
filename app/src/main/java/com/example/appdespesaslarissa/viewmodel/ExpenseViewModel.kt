package com.example.appdespesaslarissa.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.appdespesaslarissa.model.Expense
import com.example.appdespesaslarissa.model.ExpenseDao
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(private val dao: ExpenseDao) : ViewModel() {

    val allExpenses: StateFlow<List<Expense>> = dao.getAllExpenses()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = emptyList()
        )

    val totalExpenses: StateFlow<Double> = dao.getTotalExpenses()
        .map { total -> total ?: 0.0 } // Transforma nulo em 0.0
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000L),
            initialValue = 0.0
        )

    fun addExpense(descricao: String, valor: Double, categoria: String) {
        viewModelScope.launch {
            val newExpense = Expense(
                descricao = descricao,
                valor = valor,
                categoria = categoria
            )
            dao.insertExpense(newExpense)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            dao.deleteExpense(expense)
        }
    }
}