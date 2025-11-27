package com.cryptocurrency.domain.use_case.get_coin

import com.cryptocurrency.common.Resource
import com.cryptocurrency.data.remote.dto.toCoinDetailDao
import com.cryptocurrency.domain.model.CoinDetailDao
import com.cryptocurrency.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import javax.inject.Inject

class GetCoinDetailUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(coinId: String): Flow<Resource<CoinDetailDao>> = flow {
        try {
            val coinDetailData = repository.getCoinDetail(coinId).toCoinDetailDao()
            emit(value = Resource.Loading())
            emit(value = Resource.Success(data = coinDetailData))
        } catch (e: retrofit2.HttpException) {
            emit(value = Resource.Error(e.localizedMessage ?: "Something went wrong"))
        } catch (e: IOException) {
            emit(value = Resource.Error("Couldn't reach server! please check your internet"))
        }
    }
}