package dev.hbrown.contactsapi.contact

data class CreateOrUpdateContactResponse(
    val contactId: String,
    val action: ContactAction,
)
