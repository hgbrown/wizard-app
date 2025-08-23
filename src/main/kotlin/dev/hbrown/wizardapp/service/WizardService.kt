package dev.hbrown.wizardapp.service

import dev.hbrown.wizardapp.client.WizardApiClient
import dev.hbrown.wizardapp.model.UserPayload
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service


interface WizardService {
    suspend fun submitFirstName(value: String, id: String)
    suspend fun submitLastName(value: String, id: String)
    suspend fun submitEmail(value: String, id: String)
    suspend fun submitMsisdn(value: String, id: String)
}

@Service
class WizardServiceHttpImpl(
    private val client: WizardApiClient,
) : WizardService {

    override suspend fun submitFirstName(value: String, id: String) {
        log.info("Submitting first name, value=[{}]", value)
        client.submit(UserPayload(id = id, firstName = value, lastName = null, email = null, msisdn = null))
    }

    override suspend fun submitLastName(value: String, id: String) {
        log.info("Submitting last name, value=[{}]", value)
        client.submit(UserPayload(id = id, firstName = null, lastName = value, email = null, msisdn = null))
    }

    override suspend fun submitEmail(value: String, id: String) {
        log.info("Submitting email, value=[{}]", value)
        client.submit(UserPayload(id = id, firstName = null, lastName = null, email = value, msisdn = null))
    }

    override suspend fun submitMsisdn(value: String, id: String) {
        log.info("Submitting msisdn, value=[{}]", value)
        client.submit(UserPayload(id = id, firstName = null, lastName = null, email = null, msisdn = value))
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(WizardServiceHttpImpl::class.java)
    }
}
