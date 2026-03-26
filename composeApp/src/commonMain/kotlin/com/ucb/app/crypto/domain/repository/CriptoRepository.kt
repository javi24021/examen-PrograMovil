package com.ucb.app.crypto.domain.repository

import com.ucb.app.crypto.domain.model.CryptoModel

interface CriptoRepository {
    suspend fun GetCrypto(): List<CryptoModel>
}