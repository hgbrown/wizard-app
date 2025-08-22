package dev.hbrown.wizardapp.config

import dev.hbrown.wizardapp.errorLog
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.DisposableBean
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClientException
import org.springframework.web.client.RestClientResponseException

@Configuration
class CoroutineConfig {

    @Bean
    fun applicationHttpCoroutineScope(coroutineDispatchers: CoroutineDispatchers): CoroutineScope {
        log.info("Creating application http coroutineScope, coroutineDispatchers=[{}]", coroutineDispatchers)

        val handler = CoroutineExceptionHandler { _, ex ->
            val errorMessage = when (ex) {
                is RestClientResponseException -> "HTTP Rest Client Response error, statusCode=[${ex.statusCode}] message=[${ex.mostSpecificCause.message}] body=[${ex.responseBodyAsString}]"
                is RestClientException -> "HTTP Rest Client error, message=[${ex.mostSpecificCause.message}]"
                else -> "${ex.javaClass.name} HTTP error, message=[${ex.message}]"
            }

            log.error(errorMessage)
            errorLog.error(errorMessage, ex)
        }
        return CoroutineScope(SupervisorJob() + coroutineDispatchers.IO + handler)
    }

    @Bean
    fun applicationHttpScopeCloser(scope: CoroutineScope): DisposableBean = DisposableBean {
        log.info("Closing application http coroutineScope, scope=[{}]", scope)
        scope.cancel()
    }

    companion object {
        private val log: Logger = LoggerFactory.getLogger(CoroutineConfig::class.java)
    }
}
