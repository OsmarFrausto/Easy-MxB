package Navigation

sealed class AppScreens(val route:String){
    object firstScreen: AppScreens("first_screen")
    object secondScreen: AppScreens("second_screen")

    object resultScreens: AppScreens("results")
}