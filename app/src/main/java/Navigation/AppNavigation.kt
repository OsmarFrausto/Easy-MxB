package Navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import screens.MainScreen
import screens.MainFunction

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
    }

}