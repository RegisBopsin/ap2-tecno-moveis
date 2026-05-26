package br.com.ulbra.contacts

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.contacts.model.Contact
import br.com.ulbra.contacts.ui.ContactAdapter
import br.com.ulbra.contacts.ui.viewmodel.ContactViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: ContactViewModel by viewModels()

    private lateinit var adapter: ContactAdapter

    private var allContacts = listOf<Contact>()

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContentView(R.layout.activity_main)

        setupAdapter()

        setupSearch()

        setupButtons()

        setupRecyclerView()

        initViewModel()
    }

    private fun setupAdapter() {

        adapter = ContactAdapter { contact ->

            AlertDialog.Builder(this)
                .setTitle("Excluir contato")
                .setMessage("Deseja realmente excluir ${contact.nome}?")
                .setPositiveButton("Sim") { _, _ ->

                    viewModel.deleteContact(contact)
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }
    }

    private fun setupSearch() {

        val editSearch =
            findViewById<EditText>(R.id.editSearch)

        editSearch.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {}

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {

                val texto = s.toString()

                val filtrados = allContacts
                    .filter {
                        it.nome.contains(texto, ignoreCase = true)
                    }
                    .sortedBy {
                        it.nome.lowercase()
                    }

                adapter.submitList(filtrados)
            }

            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupButtons() {

        val buttonAdd =
            findViewById<Button>(R.id.buttonAddContact)

        val buttonDeleteAll =
            findViewById<Button>(R.id.buttonDeleteAllContacts)

        val editName =
            findViewById<EditText>(R.id.editContactName)

        val editPhone =
            findViewById<EditText>(R.id.editContactPhone)

        val editEmail =
            findViewById<EditText>(R.id.editContactEmail)

        buttonDeleteAll.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Excluir todos")
                .setMessage("Deseja excluir todos os contatos?")
                .setPositiveButton("Sim") { _, _ ->

                    viewModel.deleteAllContacts()
                }
                .setNegativeButton("Cancelar", null)
                .show()
        }

        buttonAdd.setOnClickListener {

            val nome = editName.text.toString().trim()

            val telefone = editPhone.text.toString().trim()

            val email = editEmail.text.toString().trim()

            if (nome.isEmpty()) {

                editName.error = "Insira um nome"

                return@setOnClickListener
            }

            if (telefone.isEmpty()) {

                editPhone.error = "Insira um número de telefone"

                return@setOnClickListener
            }

            viewModel.insertContact(
                nome = nome,
                telefone = telefone,
                email = email
            )

            editName.text.clear()
            editPhone.text.clear()
            editEmail.text.clear()

            editName.clearFocus()
            editPhone.clearFocus()
            editEmail.clearFocus()
        }
    }

    private fun setupRecyclerView() {

        val recycler =
            findViewById<RecyclerView>(R.id.recycler)

        recycler.layoutManager =
            LinearLayoutManager(this)

        recycler.adapter = adapter
    }

    private fun initViewModel() {

        viewModel.contacts.observe(this) { contacts ->

            allContacts = contacts

            adapter.submitList(
                contacts.sortedBy {
                    it.nome.lowercase()
                }
            )
        }
    }
}