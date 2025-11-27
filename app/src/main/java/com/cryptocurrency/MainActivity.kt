package com.cryptocurrency

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.cryptocurrency.presentation.coin_detail.component.CoinDetailScreen
import com.cryptocurrency.presentation.coin_list.component.CoinListScreen
import com.cryptocurrency.presentation.composeNavigation.ComposeNavigationScreen
import com.cryptocurrency.ui.theme.CryptoCurrencyTheme
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CryptoCurrencyTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = ComposeNavigationScreen.CoinListScreenNav.route
                ) {
                    composable(
                        route = ComposeNavigationScreen.CoinListScreenNav.route
                    ) {
                        CoinListScreen(navController = navController)
                    }
                    composable(
                        route = ComposeNavigationScreen.CoinDetailScreenNav.route + "/{coinId}"
                    ) {
                        CoinDetailScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CryptoCurrencyTheme {
        Greeting("Android")
    }
}