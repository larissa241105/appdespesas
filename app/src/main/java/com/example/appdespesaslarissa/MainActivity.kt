package com.example.appdespesaslarissa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.room.Room
import com.example.appdespesaslarissa.model.AppDatabase
import com.example.appdespesaslarissa.ui.telas.ExpenseScreen
import com.example.appdespesaslarissa.ui.theme.AppDespesasLarissaTheme
import com.example.appdespesaslarissa.viewmodel.ExpenseViewModel
import com.example.appdespesaslarissa.viewmodel.ExpenseViewModelFactory

class MainActivity : ComponentActivity() {

    private val db by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "expenses.db"
        ).build()
    }

    private val viewModel: ExpenseViewModel by viewModels {
        ExpenseViewModelFactory(db.expenseDao())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppDespesasLarissaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {

                    ExpenseScreen(viewModel = viewModel)
                }
            }
        }
    }
}