package screens

import Navigation.AppNavigation
import Navigation.AppScreens
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.OSFInteractive.EasyMxb.ui.theme.EasyMxbTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EasyMxbTheme {

                AppNavigation()

            }
        }
    }
}


@Composable
fun MainScreen(navController: NavController) {
    val activity = LocalContext.current as? ComponentActivity
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "¡Bienvenido Osmar!",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(

                onClick = { navController.navigate(route = AppScreens.secondScreen.route) },
                elevation = ButtonDefaults.buttonElevation()

            ) {

                Text("Entrar a la app")

            }
            Button(
                onClick = {


                        activity?.finish()
                          },
                colors = ButtonDefaults.buttonColors(Color(255,0,0))
            ){
                Text("Exit")
            }
        }
    }
}
@Preview
@Composable
fun NewPreview(){
    EasyMxbTheme {
        AppNavigation()
    }
}

