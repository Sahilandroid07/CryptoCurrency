package com.cryptocurrency.presentation.coin_detail.component

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptocurrency.common.Resource
import com.cryptocurrency.domain.use_case.get_coin.GetCoinDetailUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CoinDetailViewModel @Inject constructor(
    private val getCoinDetailUseCase: GetCoinDetailUseCase,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val _uiState = MutableStateFlow(CoinDetailUiState())
    val uiState = _uiState.asStateFlow()

    init {
        savedStateHandle.get<String>("coinId")?.let { coinId ->
            getCoinDetails(coinId)
        }
    }

    private fun getCoinDetails(coinId: String) {
        viewModelScope.launch(Dispatchers.IO) {
            getCoinDetailUseCase(coinId = coinId).collectLatest { data ->
                _uiState.update { it.copy(isApiLoading = data is Resource.Loading) }
                when(data) {
                    is Resource.Error -> {
                        _uiState.update { it.copy(errorMessage = data.message ?: "Something went wrong") }
                    }
                    is Resource.Loading -> {}
                    is Resource.Success -> {
                        _uiState.update { it.copy(coin = data.data) }
                    }
                }
            }
        }
    }
}