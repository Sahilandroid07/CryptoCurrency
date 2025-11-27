package com.cryptocurrency.presentation.coin_detail.component

import com.cryptocurrency.domain.model.CoinDao
import com.cryptocurrency.domain.model.CoinDetailDao

data class CoinDetailUiState(
    val isApiLoading: Boolean? = null,
    val errorMessage: String? = null,
    val coin: CoinDetailDao? = null
)
