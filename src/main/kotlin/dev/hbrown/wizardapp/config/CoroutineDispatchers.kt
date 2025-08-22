package dev.hbrown.wizardapp.config

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import org.springframework.stereotype.Component

interface CoroutineDispatchers {
    val Default: CoroutineDispatcher
    val IO: CoroutineDispatcher
}

@Component
object DefaultCoroutineDispatchers : CoroutineDispatchers {
    override val Default = Dispatchers.Default
    override val IO = Dispatchers.IO
}
