package com.taller.gestiontareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.taller.gestiontareas.ui.TaskFormScreen
import com.taller.gestiontareas.ui.TaskListScreen
import com.taller.gestiontareas.ui.theme.GestionTareasTheme
import com.taller.gestiontareas.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GestionTareasTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    GestionTareasApp()
                }
            }
        }
    }
}

@Composable
fun GestionTareasApp() {
    val navController = rememberNavController()
    val viewModel: TaskViewModel = viewModel()

    NavHost(navController = navController, startDestination = "lista") {

        composable("lista") {
            TaskListScreen(
                viewModel = viewModel,
                onAddTask = { navController.navigate("formulario") },
                onEditTask = { id -> navController.navigate("formulario?taskId=$id") }
            )
        }

        composable(
            route = "formulario?taskId={taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
            TaskFormScreen(
                viewModel = viewModel,
                taskId = if (taskId == -1) null else taskId,
                onDone = { navController.popBackStack() }
            )
        }
    }
}