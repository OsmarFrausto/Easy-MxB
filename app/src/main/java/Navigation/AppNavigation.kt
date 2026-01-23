package Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import screens.MainScreen
import screens.MainFunction
import screens.showResults

@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController=navController,startDestination= AppScreens.firstScreen.route){
        composable ( route= AppScreens.firstScreen.route ){
            MainScreen(navController)
        }
        composable (route= AppScreens.secondScreen.route){
            MainFunction(navController)
        }

        composable (
            route= AppScreens.resultScreens.route + "/{arrayX}/{arrayY}",
            arguments = listOf(
                navArgument("arrayX") {
                    type = NavType.FloatArrayType
                    nullable = false
                },
                navArgument("arrayY") {
                    type = NavType.FloatArrayType
                    nullable = false
                }
        )){
            backStackEntry ->
            val arrayX = backStackEntry.arguments?.getFloatArray("arrayX") ?: floatArrayOf()
            val arrayY = backStackEntry.arguments?.getFloatArray("arrayY") ?: floatArrayOf()
            showResults(navController,arrayX,arrayY)
        }
    }

}