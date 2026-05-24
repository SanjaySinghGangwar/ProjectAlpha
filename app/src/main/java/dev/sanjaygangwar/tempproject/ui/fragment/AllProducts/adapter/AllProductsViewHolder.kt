package dev.sanjaygangwar.tempproject.ui.fragment.AllProducts.adapter

import android.content.Context
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import dev.sanjaygangwar.tempproject.databinding.ProductItemListBinding
import dev.sanjaygangwar.tempproject.models.entity.Products

class AllProductsViewHolder(
    private val context: Context,
    private val bind: ProductItemListBinding,
    private val listener: AllProductsAdapter.onClickListner
) : RecyclerView.ViewHolder(bind.root), View.OnClickListener {

    private lateinit var items: Products

    init {
        bind.root.setOnClickListener(this)
    }

    fun bind(data: Products) {
        this.items = data
        bind.title.text = data.title

    }

    override fun onClick(p0: View) {
        when (p0) {
            bind.root -> {
                listener.onItemCLicked(items)
            }
        }
    }
}