package com.cryptocurrency.presentation.coin_list.component

import com.cryptocurrency.domain.model.CoinDao

data class CoinListUiState(
    val isApiLoading: Boolean? = null,
    val errorMessage: String? = null,
    val coinList: List<CoinDao>? = null
)
