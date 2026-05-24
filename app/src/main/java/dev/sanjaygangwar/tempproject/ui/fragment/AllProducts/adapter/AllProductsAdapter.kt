package dev.sanjaygangwar.tempproject.ui.fragment.AllProducts.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dev.sanjaygangwar.tempproject.databinding.CharacterItemBinding
import dev.sanjaygangwar.tempproject.databinding.ProductItemListBinding
import dev.sanjaygangwar.tempproject.models.entity.Products
import dev.sanjaygangwar.tempproject.ui.fragment.home.adapter.HomeRecyclerAdapter

class AllProductsAdapter(
    private val context: Context,
    private val listener: AllProductsAdapter.onClickListner
) : RecyclerView.Adapter<AllProductsViewHolder>() {

    interface onClickListner {
        fun onItemCLicked(products: Products)
    }

    private val items = ArrayList<Products>()

    fun setItems(items: ArrayList<Products>) {
        this.items.clear()
        this.items.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int,
    ): AllProductsViewHolder {
        val binding: ProductItemListBinding =
            ProductItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        return AllProductsViewHolder(context, binding, listener)
    }

    override fun onBindViewHolder(holder: AllProductsViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int {
        return items.size
    }

}

