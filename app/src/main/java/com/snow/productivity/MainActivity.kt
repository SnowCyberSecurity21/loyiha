package com.snow.productivity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.snow.productivity.data.local.database.AppDatabase
import com.snow.productivity.repository.ProductivityRepository
import com.snow.productivity.ui.navigation.AppNavGraph
import com.snow.productivity.ui.theme.BudgetAppTheme
import com.snow.productivity.viewmodel.ProductivityViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            val context = androidx.compose.ui.platform.LocalContext.current
            val database = remember { AppDatabase.getDatabase(context) }
            val repository = remember { ProductivityRepository(database.noteDao(), database.taskDao()) }
            
            val productivityViewModel: ProductivityViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return ProductivityViewModel(repository) as T
                    }
                }
            )

            BudgetAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = androidx.compose.material3.MaterialTheme.colorScheme.background
                ) {
                    AppNavGraph(viewModel = productivityViewModel)
                }
            }
        }
    }
}
