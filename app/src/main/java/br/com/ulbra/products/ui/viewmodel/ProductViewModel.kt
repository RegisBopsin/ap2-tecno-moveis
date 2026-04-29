package br.com.ulbra.products.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import br.com.ulbra.products.data.ProdutoRepository
import br.com.ulbra.products.model.Product

class ProductViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()

    val products: LiveData<List<Product>> = _products
    val repository = ProdutoRepository()

    fun getProducts() {
        _products.value = repository.getProdutos()
    }

    fun insertProduct() {
        val lista = repository.getProdutos().toMutableList()
        lista.add(0, Product(99, "teste", 10.0))
        _products.value = lista
    }
}