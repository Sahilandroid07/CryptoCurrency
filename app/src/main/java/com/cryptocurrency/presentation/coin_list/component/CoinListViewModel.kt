package com.cryptocurrency.presentation.coin_list.component

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cryptocurrency.common.Resource
import com.cryptocurrency.domain.model.CoinDao
import com.cryptocurrency.domain.use_case.get_all_coin.GetAllCoinUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class CoinListViewModel @Inject constructor(
    private val getAllCoinUseCase: GetAllCoinUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(CoinListUiState())
    val uiState = _uiState.asStateFlow()

    init {
        getAllCoin()
    }

    private fun getAllCoin() {
        viewModelScope.launch(Dispatchers.IO) {
            getAllCoinUseCase().collectLatest { data ->
                _uiState.update { it.copy(isApiLoading = data is Resource.Loading) }
                when(data) {
                    is Resource.Error -> {
                        _uiState.update { it.copy(errorMessage = data.message ?: "Something went wrong") }
                    }
                    is Resource.Loading -> {}
                    is Resource.Success -> {
                        _uiState.update { it.copy(coinList = data.data) }
                    }
                }
            }
        }
    }
}