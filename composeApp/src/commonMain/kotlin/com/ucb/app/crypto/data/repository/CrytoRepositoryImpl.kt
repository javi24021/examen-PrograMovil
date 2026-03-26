package com.ucb.app.crypto.data.repository

import com.ucb.app.crypto.data.datasource.CryptoRemoteDataSource
import com.ucb.app.crypto.data.mapper.toModel
import com.ucb.app.crypto.domain.model.CryptoModel
import com.ucb.app.crypto.domain.repository.CriptoRepository

class CrytoRepositoryImpl(
    private val remote : CryptoRemoteDataSource
    ): CriptoRepository {
    override suspend fun GetCrypto(): List<CryptoModel>{
        val response = remote.GetCrypto()
        return response.map{it.toModel()}
    }
}