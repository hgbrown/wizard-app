package dev.hbrown.contactsapi.contact

import jakarta.validation.constraints.NotBlank

data class CreateOrUpdateContactRequest(
    @field:NotBlank
    val id: String,
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val msisdn: String?,
)
