package com.cryptocurrency.data.remote.service

import com.cryptocurrency.data.remote.dto.CoinDetailDto
import com.cryptocurrency.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CoinPaprikaService {

    @GET("v1/coins")
    suspend fun getAllCoin(): List<CoinDto>

    @GET("v1/coins/{coinId}")
    suspend fun getCoinsById(@Path("coinId") coinId: String): CoinDetailDto
}