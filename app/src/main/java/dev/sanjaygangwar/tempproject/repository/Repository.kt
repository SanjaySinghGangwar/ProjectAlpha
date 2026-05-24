package dev.sanjaygangwar.tempproject.repository

import dev.sanjaygangwar.tempproject.repository.offline.dao.mainDao
import dev.sanjaygangwar.tempproject.repository.online.datasource.RemoteDataSource
import dev.sanjaygangwar.tempproject.utils.network.retrofit.operations.performGetOperation
import javax.inject.Inject

class Repository @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
    private val localDataSource: mainDao
) {

    fun getAllCharacter() = performGetOperation(
        databaseQuery = { localDataSource.getAllCharacters() },
        networkCall = { remoteDataSource.getAllCharacter() },
        saveCallResult = { it.data.let { networkResponse -> localDataSource.insertAll(networkResponse) } }
    )


    fun getAllProducts() = performGetOperation(
        databaseQuery = {localDataSource.getAllProducts()},
        networkCall ={ remoteDataSource.getALlProducts()},
        saveCallResult = {it.let { it-> localDataSource.insertProductsList(it)}},
    )

    fun getProductDetails(id: Int) = performGetOperation(
        databaseQuery = {localDataSource.getProduct(id)},
        networkCall ={ remoteDataSource.getProductDetails(id)},
        saveCallResult = {it.let { it-> localDataSource.insertProduct(it)}},
    )
}