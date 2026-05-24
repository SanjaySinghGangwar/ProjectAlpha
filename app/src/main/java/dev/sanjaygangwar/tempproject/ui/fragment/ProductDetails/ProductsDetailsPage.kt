package dev.sanjaygangwar.tempproject.ui.fragment.ProductDetails

import android.view.View
import androidx.fragment.app.viewModels
import androidx.navigation.NavArgs
import androidx.navigation.fragment.navArgs
import dev.sanjaygangwar.tempproject.databinding.FragmentProductsDetailsPageBinding
import dev.sanjaygangwar.tempproject.ui.base.BaseFragment
import dev.sanjaygangwar.tempproject.ui.fragment.home.HomeViewModel
import dev.sanjaygangwar.tempproject.utils.extenstionfuntions.ImageExtensions.hide
import dev.sanjaygangwar.tempproject.utils.extenstionfuntions.ImageExtensions.show
import dev.sanjaygangwar.tempproject.utils.network.retrofit.Resource
import kotlin.getValue

class ProductsDetailsPage :
    BaseFragment<FragmentProductsDetailsPageBinding>(FragmentProductsDetailsPageBinding::inflate) {

    private val viewModel: HomeViewModel by viewModels()
    private val data: ProductsDetailsPageArgs by navArgs()

    override suspend fun getDataFromTheServer() {}
    override fun initAllComponents() {

    }

    override fun initAllObserver() {
        viewModel.getProductInfo(data.productID).observe(viewLifecycleOwner) { value ->
            when (value.status) {
                Resource.Status.LOADING -> {
                    bind?.progressBar?.show()
                }

                Resource.Status.SUCCESS -> {
                    bind?.progressBar?.hide()
                    value.data?.let { data ->
                        bind?.title?.text = data.title
                    }
                }

                Resource.Status.ERROR -> {
                    bind?.progressBar?.hide()
                }
            }
        }
    }

    override fun initOnClickListener() {}
    override fun onViewClicker(p0: View?) {}

}