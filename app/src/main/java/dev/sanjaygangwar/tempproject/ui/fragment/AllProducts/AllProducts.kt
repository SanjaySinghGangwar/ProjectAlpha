package dev.sanjaygangwar.tempproject.ui.fragment.AllProducts

import android.view.View
import androidx.fragment.app.viewModels
import dagger.hilt.android.AndroidEntryPoint
import dev.sanjaygangwar.tempproject.databinding.FragmentAllProductsBinding
import dev.sanjaygangwar.tempproject.models.entity.Products
import dev.sanjaygangwar.tempproject.ui.base.BaseFragment
import dev.sanjaygangwar.tempproject.ui.fragment.AllProducts.adapter.AllProductsAdapter
import dev.sanjaygangwar.tempproject.ui.fragment.home.HomeViewModel
import dev.sanjaygangwar.tempproject.utils.extenstionfuntions.ImageExtensions.hide
import dev.sanjaygangwar.tempproject.utils.extenstionfuntions.ImageExtensions.show
import dev.sanjaygangwar.tempproject.utils.network.retrofit.Resource


// todo :: need to call the main api with list of all the
@AndroidEntryPoint
class AllProducts : BaseFragment<FragmentAllProductsBinding>(FragmentAllProductsBinding::inflate),
    AllProductsAdapter.onClickListner {

    private val viewModel: HomeViewModel by viewModels()
    var adapter: AllProductsAdapter? = null

    override suspend fun getDataFromTheServer() {}

    override fun initAllComponents() {
        adapter = context?.let { AllProductsAdapter(it, this@AllProducts) }
        bind?.productsRecycler?.adapter = adapter
    }

    override fun initAllObserver() {
        viewModel.productList.observe(viewLifecycleOwner) { value ->
            when (value.status) {
                Resource.Status.LOADING -> {
                    bind?.progressBar?.show()
                }

                Resource.Status.SUCCESS -> {
                    bind?.progressBar?.hide()
                    value.data?.let { adapter?.setItems(it as ArrayList) }
                }

                Resource.Status.ERROR -> {
                    bind?.progressBar?.hide()
                }
            }
        }
    }

    override fun initOnClickListener() {

    }

    override fun onViewClicker(p0: View?) {}
    override fun onItemCLicked(products: Products) {
        val action = AllProductsDirections.actionAllProductsToProductsDetailsPage(products.id)
        action.navigate()
    }
}