package dev.hbrown.contactsapi.contact

data class Contact(
    val id: String,
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val msisdn: String?,
) {

    companion object {
        fun from(createOrUpdateContactRequest: CreateOrUpdateContactRequest): Contact =
            Contact(
                id = createOrUpdateContactRequest.id,
                firstName = createOrUpdateContactRequest.firstName,
                lastName = createOrUpdateContactRequest.lastName,
                email = createOrUpdateContactRequest.email,
                msisdn = createOrUpdateContactRequest.msisdn,
            )
    }
}

fun Contact.update(createOrUpdateContactRequest: CreateOrUpdateContactRequest): Contact =
    Contact(
        id = this.id,
        firstName = createOrUpdateContactRequest.firstName ?: this.firstName,
        lastName = createOrUpdateContactRequest.lastName ?: this.lastName,
        email = createOrUpdateContactRequest.email ?: this.email,
        msisdn = createOrUpdateContactRequest.msisdn ?: this.msisdn,
    )
