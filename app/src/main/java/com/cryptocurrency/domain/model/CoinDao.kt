package com.cryptocurrency.domain.model

import com.google.gson.annotations.SerializedName

data class CoinDao(
    val id: String?,
    val isActive: Boolean?,
    val name: String?,
    val rank: Int?,
    val symbol: String?,
)
