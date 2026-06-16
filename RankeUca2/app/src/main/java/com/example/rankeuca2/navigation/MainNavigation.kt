package com.example.rankeuca2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.rankeuca2.screens.OptionsScreen
import com.example.rankeuca2.screens.QuestionsScreen

@Composable
fun MainNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Questions
    ) {
        composable<Routes.Questions> {
            QuestionsScreen(
                onQuestionClick = { id ->
                    navController.navigate(Routes.Options(id))
                }
            )
        }

        composable<Routes.Options> { backStackEntry ->
            val options: Routes.Options = backStackEntry.toRoute()
            OptionsScreen(questionId = options.questionId)
        }
    }
}
