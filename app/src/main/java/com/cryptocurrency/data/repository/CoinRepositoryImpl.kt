package com.cryptocurrency.data.repository

import com.cryptocurrency.data.remote.dto.CoinDetailDto
import com.cryptocurrency.data.remote.dto.CoinDto
import com.cryptocurrency.data.remote.service.CoinPaprikaService
import com.cryptocurrency.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val coinService: CoinPaprikaService
): CoinRepository {

    override suspend fun getAllCoin(): List<CoinDto> {
        return coinService.getAllCoin()
    }

    override suspend fun getCoinDetail(coinId: String): CoinDetailDto {
        return coinService.getCoinsById(coinId = coinId)
    }

}