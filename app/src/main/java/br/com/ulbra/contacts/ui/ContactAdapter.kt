package br.com.ulbra.contacts.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import br.com.ulbra.contacts.R
import br.com.ulbra.contacts.model.Contact

class ContactAdapter(
    private val onDeleteClick: (Contact) -> Unit,
) : ListAdapter<Contact, ContactAdapter.ContactViewHolder>(ContactDiffCallback()) {

    class ContactViewHolder(
        itemView: View,
        private val onDeleteClick: (Contact) -> Unit
    ) : RecyclerView.ViewHolder(itemView) {

        private val textContactName: TextView =
            itemView.findViewById(R.id.textContactName)

        private val textContactPhone: TextView =
            itemView.findViewById(R.id.textContactPhone)

        private val textContactEmail: TextView =
            itemView.findViewById(R.id.textContactEmail)

        private val buttonDeleteContact: Button =
            itemView.findViewById(R.id.buttonDeleteContact)

        fun bind(contact: Contact) {

            textContactName.text = contact.nome
            textContactPhone.text = contact.telefone
            textContactEmail.text = contact.email

            buttonDeleteContact.setOnClickListener {
                onDeleteClick(contact)
            }
        }
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ContactViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.contact_item, parent, false)

        return ContactViewHolder(view, onDeleteClick)
    }

    override fun onBindViewHolder(
        holder: ContactViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }
}

class ContactDiffCallback : DiffUtil.ItemCallback<Contact>() {

    override fun areItemsTheSame(
        oldItem: Contact,
        newItem: Contact
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: Contact,
        newItem: Contact
    ): Boolean {
        return oldItem == newItem
    }
}