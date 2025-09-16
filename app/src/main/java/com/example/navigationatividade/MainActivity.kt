package com.example.navigationatividade
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.navigationatividade.ui.theme.NavigationAtividadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NavigationAtividadeTheme {
                var navController = rememberNavController()
                NavHost(navController = navController, startDestination = "login") {
                    composable(route = "login") {
                        LoginScreen(navController)
                    }
                    composable(route = "home"){
                        HomeScreen(navController)
                    }
                    composable(route = "cadastro"){
                        CadastroScreen(navController)
                    }


                }
            }
        }
    }
}
