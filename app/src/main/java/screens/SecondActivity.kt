package screens

import Navigation.AppScreens
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.em
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.OSFInteractive.EasyMxb.ui.theme.EasyMxbTheme



class SecondActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EasyMxbTheme {



            }
        }
    }
}

var xPointSender= emptyArray<Float>()
var yPointSender= emptyArray<Float>()


@Composable
fun MainFunction(navController: NavController){
    var xPoint by remember { mutableStateOf("") }
    var yPoint by remember { mutableStateOf("") }
    Scaffold(modifier = Modifier.fillMaxSize()) {innerPadding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Insert your point here", fontSize = 30.sp)
            Row(){
            Text("(", fontSize = 45.sp)
                TextField(value=xPoint, onValueChange = {xPoint=it},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.
                    size(width = 100.dp, height = 50.dp))
                Text(" , " , fontSize = 45.sp)
                TextField(value=yPoint, onValueChange = {yPoint=it},
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.
                    size(width = 100.dp, height = 50.dp))
                Text(")", fontSize = 45.sp)
            }
        Row(){
            Button(onClick = {
                xPointSender+=xPoint.toFloat()
                yPointSender+=yPoint.toFloat()
//TODO Arreglar array y quizas cambiar a list
                xPoint=""
                yPoint=""

            }) {
                Text("Save point")
            }
            Spacer(Modifier.width(20.dp))
            Button(onClick = {
                navController.navigate(AppScreens.resultScreens.route + "/"+xPointSender+ "/"+yPointSender)

            }) {
                Text("That's all the points")
            }
        }

        }
    }
}



@Preview
@Composable
fun PreviewFunction(){
    val novController = rememberNavController()
    MainFunction(navController = novController)
}





