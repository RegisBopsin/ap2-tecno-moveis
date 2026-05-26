package br.com.ulbra.contacts.data

import androidx.lifecycle.LiveData
import br.com.ulbra.contacts.model.Contact
import br.com.ulbra.contacts.data.local.ContactDao

class ContactRepository(
    private val contactDao: ContactDao
) {

    val contacts: LiveData<List<Contact>> = contactDao.getContacts()

    suspend fun insertContact(contact: Contact) {
        contactDao.insertContact(contact)
    }

    suspend fun deleteContactById(id: Int) {
        contactDao.deleteContactById(id)
    }

    suspend fun deleteAllContacts() {
        contactDao.deleteAllContacts()
    }
}