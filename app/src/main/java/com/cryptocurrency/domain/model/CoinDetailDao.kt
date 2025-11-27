package com.cryptocurrency.domain.model

import com.cryptocurrency.data.remote.dto.TeamMember

data class CoinDetailDao(
    val coinId: String?,
    val name: String?,
    val description: String?,
    val symbol: String?,
    val rank: Int?,
    val isActive: Boolean?,
    val tags: List<String>,
    val team: List<TeamMember>?
)
