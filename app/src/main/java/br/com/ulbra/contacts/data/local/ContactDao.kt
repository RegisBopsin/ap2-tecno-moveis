package br.com.ulbra.contacts.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import br.com.ulbra.contacts.model.Contact

@Dao
interface ContactDao {

    @Insert
    suspend fun insertContact(contact: Contact)

    @Query("SELECT * FROM contacts ORDER BY nome ASC")
    fun getContacts(): LiveData<List<Contact>>

    @Query("DELETE FROM contacts WHERE id = :id")
    suspend fun deleteContactById(id: Int)

    @Query("DELETE FROM contacts")
    suspend fun deleteAllContacts()
}