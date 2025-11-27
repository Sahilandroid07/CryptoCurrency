package com.cryptocurrency.domain.use_case.get_all_coin

import com.cryptocurrency.common.Resource
import com.cryptocurrency.data.remote.dto.toCoinDao
import com.cryptocurrency.domain.model.CoinDao
import com.cryptocurrency.domain.repository.CoinRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import javax.inject.Inject

class GetAllCoinUseCase @Inject constructor(
    private val repository: CoinRepository
) {
    operator fun invoke(): Flow<Resource<List<CoinDao>>> = flow {
        try {
            val coinData = repository.getAllCoin().map { it.toCoinDao() }
            emit(value = Resource.Loading())
            emit(value = Resource.Success(coinData))
        } catch (e: HttpException) {
            emit(value = Resource.Error(e.localizedMessage ?: "Something went wrong"))
        } catch (e: IOException) {
            emit(value = Resource.Error("Couldn't reach server! please check your internet"))
        }
    }
}