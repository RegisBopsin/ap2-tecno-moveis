package br.com.ulbra.products.ui

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.products.R
import br.com.ulbra.products.model.Product

class ProductAdapter(var totalViewHolder: Int = 0, var totalBind: Int = 0) :
    ListAdapter<Product, ProductAdapter.ProductViewHolder>(ProductDiffCallback()) {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        private val textProductName: TextView =
            itemView.findViewById(R.id.textProductName)

        private val textProductPrice: TextView =
            itemView.findViewById(R.id.textProductPrice)

        fun bind(product: Product) {
            textProductName.text = product.name
            textProductPrice.text = "R$ %.2f".format(product.price)
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {

        Log.i("CreateViewHolder", (totalViewHolder++).toString())
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.product_item, parent, false)

        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        Log.i("Binding", (totalBind++).toString())

        holder.bind(getItem(position))
    }
}

class ProductDiffCallback : DiffUtil.ItemCallback<Product>() {

    override fun areItemsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Product,
        newItem: Product
    ): Boolean {
        return oldItem == newItem
    }
}