package br.com.ulbra.contacts.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "contacts")
data class Contact(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nome: String,
    val telefone: String,
    val email: String
)