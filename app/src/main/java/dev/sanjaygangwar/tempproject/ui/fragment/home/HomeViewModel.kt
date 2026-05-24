package dev.sanjaygangwar.tempproject.ui.fragment.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dev.sanjaygangwar.tempproject.models.entity.Products
import dev.sanjaygangwar.tempproject.repository.Repository
import dev.sanjaygangwar.tempproject.utils.network.retrofit.Resource
import org.jetbrains.annotations.Async
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: Repository
) : ViewModel() {

    fun getProductInfo(productID: Int): LiveData<Resource<Products>> {
        return repository.getProductDetails(productID)
    }

    val productList = repository.getAllProducts()
}