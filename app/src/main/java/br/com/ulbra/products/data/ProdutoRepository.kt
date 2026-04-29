package br.com.ulbra.products.data

import br.com.ulbra.products.model.Product

class ProdutoRepository {
    fun getProdutos() = mutableListOf(
        Product(1, "Produto 1", 10.0),
        Product(2, "Produto 2", 12.5),
        Product(3, "Produto 3", 8.9),
        Product(4, "Produto 4", 15.0),
        Product(5, "Produto 5", 20.0),
        Product(6, "Produto 6", 7.5),
        Product(7, "Produto 7", 9.9),
        Product(8, "Produto 8", 14.3),
        Product(9, "Produto 9", 11.7),
        Product(10, "Produto 10", 18.0),
        Product(11, "Produto 11", 6.0),
        Product(12, "Produto 12", 13.2),
        Product(13, "Produto 13", 21.0),
        Product(14, "Produto 14", 5.5),
        Product(15, "Produto 15", 16.8),
        Product(16, "Produto 16", 19.9),
        Product(17, "Produto 17", 22.5),
        Product(18, "Produto 18", 17.3),
        Product(19, "Produto 19", 4.9),
        Product(20, "Produto 20", 23.0),
        Product(21, "Produto 21", 24.5),
        Product(22, "Produto 22", 26.0),
        Product(23, "Produto 23", 27.5),
        Product(24, "Produto 24", 29.0),
        Product(25, "Produto 25", 30.0),
        Product(26, "Produto 26", 31.5),
        Product(27, "Produto 27", 33.0),
        Product(28, "Produto 28", 34.5),
        Product(29, "Produto 29", 36.0),
        Product(30, "Produto 30", 37.5)
    )
}