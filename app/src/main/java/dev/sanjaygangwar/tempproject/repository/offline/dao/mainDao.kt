package dev.sanjaygangwar.tempproject.repository.offline.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import dev.sanjaygangwar.tempproject.models.entity.Characters
import dev.sanjaygangwar.tempproject.models.entity.ProductList
import dev.sanjaygangwar.tempproject.models.entity.Products


@Dao
interface mainDao {
    // Function to get all characters from the local database
    @Query("SELECT * FROM characters")
    fun getAllCharacters(): LiveData<List<Characters>>

    // Function to insert all characters into the local database
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(characters: List<Characters>)

    // Optionally, you can add additional methods like deleting all characters
    // @Query("DELETE FROM characters")
    // suspend fun deleteAll()

    @Query("Select * FROM Products")
    fun getAllProducts(): LiveData<List<Products>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProductsList(productsList: ArrayList<Products>)


    // todo :: need to update the query for insert product
    @Query("Select * FROM Products where id")
    fun getProduct(id: Int): LiveData<Products>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(productsList: Products)
}