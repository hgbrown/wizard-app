package dev.hbrown.contactsapi.contact

import jakarta.validation.Valid
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.MediaType
import org.springframework.web.bind.annotation.*
import java.util.concurrent.ConcurrentHashMap

@RestController
@RequestMapping("/api/contact")
class ContactController {

    private val contacts: MutableMap<String, Contact> = ConcurrentHashMap<String, Contact>()

    @GetMapping(produces = [MediaType.APPLICATION_JSON_VALUE])
    fun getAllContacts(): List<Contact> = contacts.values.toList()

    @PostMapping(consumes = [MediaType.APPLICATION_JSON_VALUE], produces = [MediaType.APPLICATION_JSON_VALUE])
    fun createOrUpdateContact(@RequestBody @Valid createOrUpdateContactRequest: CreateOrUpdateContactRequest): CreateOrUpdateContactResponse {
        log.info("Create or update contact request received, createOrUpdateContactRequest=[{}]", createOrUpdateContactRequest)

        val actionRef = java.util.concurrent.atomic.AtomicReference<ContactAction>()
        val updatedContact = contacts.compute(createOrUpdateContactRequest.id) { _, existing ->
            if (existing == null) {
                log.info("Contact does not exist - creating new contact, id=[{}]", createOrUpdateContactRequest.id)
                actionRef.set(ContactAction.CREATED)
                Contact.from(createOrUpdateContactRequest)
            } else {
                log.info("Contact already exists - update existing contact, id=[{}]", createOrUpdateContactRequest.id)
                actionRef.set(ContactAction.UPDATED)
                existing.update(createOrUpdateContactRequest)
            }
        }!! //safe - contact is always returned from the compute function
        return CreateOrUpdateContactResponse(updatedContact.id, actionRef.get())
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(ContactController::class.java)
    }
}
