package br.com.ulbra.products

import android.os.Build
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.products.ui.ProductAdapter
import br.com.ulbra.products.ui.viewmodel.ProductViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: ProductViewModel by viewModels()

    @RequiresApi(Build.VERSION_CODES.VANILLA_ICE_CREAM)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        /// ESTOU PEGANDO MINHA LISTA E DIZENDO QUE VAI TER ALGM ADAPTANDO OS DADOS PRA ELA APRESENTAR
        val recycler = findViewById<RecyclerView>(R.id.recycler)
        val adapter = ProductAdapter()

        recycler.adapter = adapter

        viewModel.getProducts()

        viewModel.products.observe(this) {
            adapter.submitList(it)
        }

        val btn = findViewById<Button>(R.id.btnRemove)

        btn.setOnClickListener {
            viewModel.insertProduct()
        }

        println("Rotate")
    }

    override fun onStop() {
        super.onStop()
    }

    override fun onDestroy() {
        super.onDestroy()
    }
}