package com.ucb.app.crypto.data.datasource

import com.ucb.app.crypto.data.dto.CryptoDto

interface CryptoRemoteDataSource {
    suspend fun GetCrypto():List<CryptoDto>
}