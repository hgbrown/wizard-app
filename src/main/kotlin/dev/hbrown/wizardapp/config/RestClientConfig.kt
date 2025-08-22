package dev.hbrown.wizardapp.config

import dev.hbrown.wizardapp.client.WizardApiClient
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClient
import org.springframework.web.client.support.RestClientAdapter
import org.springframework.web.service.invoker.HttpServiceProxyFactory

@Configuration
class RestClientConfig(
    @param:Value("\${api.base-url}") private val apiBaseUrl: String,
) {

    @Bean
    fun wizardApiClient(builder: RestClient.Builder): WizardApiClient {
        log.info("Creating RestClient for wizard app, apiBaseUrl=[{}]", apiBaseUrl)

        val restClient = builder.baseUrl(apiBaseUrl).build()
        val factory = HttpServiceProxyFactory.builderFor(RestClientAdapter.create(restClient)).build()
        return factory.createClient(WizardApiClient::class.java)
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(RestClientConfig::class.java)
    }
}
