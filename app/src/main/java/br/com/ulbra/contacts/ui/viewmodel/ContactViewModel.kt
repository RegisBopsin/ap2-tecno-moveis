package br.com.ulbra.contacts.ui.viewmodel

import br.com.ulbra.contacts.model.Contact
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import br.com.ulbra.contacts.data.ContactRepository
import br.com.ulbra.contacts.data.local.AppDatabase
import kotlinx.coroutines.launch

class ContactViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val database = AppDatabase.getDatabase(application)

    private val repository = ContactRepository(
        database.contactDao()
    )

    val contacts: LiveData<List<Contact>> = repository.contacts

    fun insertContact(
        nome: String,
        telefone: String,
        email: String
    ) {

        viewModelScope.launch {

            val contact = Contact(
                nome = nome,
                telefone = telefone,
                email = email
            )

            repository.insertContact(contact)
        }
    }

    fun deleteContact(contact: Contact) {

        viewModelScope.launch {
            repository.deleteContactById(contact.id)
        }
    }

    fun deleteAllContacts() {

        viewModelScope.launch {
            repository.deleteAllContacts()
        }
    }
}