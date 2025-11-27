package com.cryptocurrency.presentation.coin_list.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.cryptocurrency.domain.model.CoinDao
import com.cryptocurrency.presentation.composeNavigation.ComposeNavigationScreen
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

@Composable
fun CoinListScreen(
    navController: NavController,
    viewModel: CoinListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    CoinListComponent(
        modifier = Modifier.statusBarsPadding(),
        uiState = uiState,
        onCoinItemClick = {
            navController.navigate(ComposeNavigationScreen.CoinDetailScreenNav.route + "/${it.id}")
        }
    )
}

@Composable
fun CoinListComponent(
    modifier: Modifier = Modifier,
    uiState: CoinListUiState,
    onCoinItemClick: (CoinDao) -> Unit
) {
    val items = uiState.coinList ?: emptyList()
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.Black.copy(alpha = 0.5f))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(items) { coin ->
                CoinListItem(
                    coin = coin,
                    onCoinItemClick = { onCoinItemClick(coin) }
                )
            }
        }
        if (!uiState.errorMessage.isNullOrBlank()) {
            Text(
                text = uiState.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.inverseSurface,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.align(Alignment.Center)
            )
        }
        if (uiState.isApiLoading == true) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}

@Composable
fun CoinListItem(
    modifier: Modifier = Modifier,
    coin: CoinDao,
    onCoinItemClick: (CoinDao) -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.fillMaxWidth()
            .clickable{ onCoinItemClick(coin) }
            .padding(16.dp)
    ) {
        Text(
            text = "${coin.rank}. ${coin.name} (${coin.symbol})",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.inverseSurface,
            overflow = TextOverflow.Ellipsis
        )
        val text = if (coin.isActive == true) "Active" else "Inactive"
        val color = if (coin.isActive == true) Color.Green else Color.Red
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            fontStyle = FontStyle.Italic,
            color = color,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CoinListPreview() {
    CoinListComponent(
        uiState = CoinListUiState(
            coinList = getCoinList()
        ),
        onCoinItemClick = {}
    )
}

private fun getCoinList(): List<CoinDao> {
    val coinList = """
        [
          {
            "id": "bitcoin",
            "isActive": true,
            "name": "Bitcoin",
            "rank": 1,
            "symbol": "BTC"
          },
          {
            "id": "ethereum",
            "isActive": true,
            "name": "Ethereum",
            "rank": 2,
            "symbol": "ETH"
          },
          {
            "id": "tether",
            "isActive": true,
            "name": "Tether",
            "rank": 3,
            "symbol": "USDT"
          },
          {
            "id": "cardano",
            "isActive": true,
            "name": "Cardano",
            "rank": 4,
            "symbol": "ADA"
          },
          {
            "id": "dogecoin",
            "isActive": false,
            "name": "Dogecoin",
            "rank": 5,
            "symbol": "DOGE"
          }
        ]

    """.trimIndent()
    val type = object : TypeToken<List<CoinDao>>() {}.type
    return Gson().fromJson(coinList, type)
}