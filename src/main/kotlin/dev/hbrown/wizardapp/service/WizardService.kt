package dev.hbrown.wizardapp.service

import dev.hbrown.wizardapp.client.WizardApiClient
import dev.hbrown.wizardapp.model.UserPayload
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service


interface WizardService {
    fun submitFirstName(value: String, id: String)
    fun submitLastName(value: String, id: String)
    fun submitEmail(value: String, id: String)
    fun submitMsisdn(value: String, id: String)
}

@Service
class WizardServiceHttpImpl(
    private val client: WizardApiClient,
    private val applicationHttpCoroutineScope: CoroutineScope,
) : WizardService {

    override fun submitFirstName(value: String, id: String) {
        log.info("Submitting first name, value=[{}]", value)
        applicationHttpCoroutineScope.launch { client.submit(UserPayload(id = id, firstName = value, lastName = null, email = null, msisdn = null)) }
    }

    override fun submitLastName(value: String, id: String) {
        log.info("Submitting last name, value=[{}]", value)
        applicationHttpCoroutineScope.launch { client.submit(UserPayload(id = id, firstName = null, lastName = value, email = null, msisdn = null)) }
    }

    override fun submitEmail(value: String, id: String) {
        log.info("Submitting email, value=[{}]", value)
        applicationHttpCoroutineScope.launch { client.submit(UserPayload(id = id, firstName = null, lastName = null, email = value, msisdn = null)) }
    }

    override fun submitMsisdn(value: String, id: String) {
        log.info("Submitting msisdn, value=[{}]", value)
        applicationHttpCoroutineScope.launch { client.submit(UserPayload(id = id, firstName = null, lastName = null, email = null, msisdn = value)) }
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(WizardServiceHttpImpl::class.java)
    }
}
