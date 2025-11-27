package com.cryptocurrency.presentation.composeNavigation

sealed class ComposeNavigationScreen(val route: String) {
    object CoinListScreenNav: ComposeNavigationScreen("coin_list_screen")
    object CoinDetailScreenNav: ComposeNavigationScreen("coin_detail_screen")
}