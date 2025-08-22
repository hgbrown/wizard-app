package dev.hbrown.wizardapp.model

data class UserPayload(
    val firstName: String?,
    val lastName: String?,
    val email: String?,
    val msisdn: String?,
    val id: String,
)
