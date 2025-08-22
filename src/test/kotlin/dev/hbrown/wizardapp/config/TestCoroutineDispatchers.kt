package dev.hbrown.wizardapp.config

import kotlinx.coroutines.test.StandardTestDispatcher
import org.springframework.context.annotation.Primary

@Primary
object TestCoroutineDispatchers : CoroutineDispatchers {
    override val Default = StandardTestDispatcher()
    override val IO = StandardTestDispatcher()
}
