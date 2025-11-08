package com.taskfy.navigation

//
//import androidx.compose.runtime.Composable
//import androidx.navigation.compose.NavHost
//import androidx.navigation.compose.composable
//import androidx.navigation.compose.rememberNavController
//import androidx.navigation.toRoute
//import com.taskfy.ui.view.addedit.AddEditScreen
//import com.taskfy.ui.view.tasks.ListTaskScreen
//import kotlinx.serialization.Serializable
//
//@Serializable
//object ListRoute
//
//@Serializable
//data class AddEditRoute(val id: Long? = null)
//
//@Composable
//fun TodoNavHost() {
//    val navController = rememberNavController()
//    NavHost(navController = navController, startDestination = ListRoute) {
//        composable<ListRoute>{
//            ListTaskScreen(
//                navigateToAddEditScreen = { id ->
//                    navController.navigate(AddEditRoute(id))
//                }
//            )
//        }
//
//        composable<AddEditRoute>{ backStackEntry ->
//            val addEditRoute = backStackEntry.toRoute<AddEditRoute>()
////            AddEditScreen(
//////                id = addEditRoute.id,
//////                navigateBack = {
//////                    navController.popBackStack()
//////                }
////            )
//        }
//    }
//}