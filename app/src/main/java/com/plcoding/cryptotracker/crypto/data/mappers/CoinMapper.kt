package com.plcoding.cryptotracker.crypto.data.mappers

import com.plcoding.cryptotracker.crypto.data.networking.dto.CoinDto
import com.plcoding.cryptotracker.crypto.domain.Coin

fun CoinDto.toCoin(): Coin = Coin(
    id = this.id,
    rank = this.rank,
    name = this.name,
    priceUsd = this.priceUsd,
    symbol = this.symbol,
    marketCapUsd = this.marketCapUsd,
    changePercent24Hr = this.changePercent24Hr
)