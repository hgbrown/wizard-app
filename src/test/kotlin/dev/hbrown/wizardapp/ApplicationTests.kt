package dev.hbrown.wizardapp

import dev.hbrown.wizardapp.config.TestCoroutineDispatchers
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.context.annotation.Import

@SpringBootTest
@Import(TestCoroutineDispatchers::class)
class ApplicationTests {

    @Test
    fun contextLoads() {
    }

}
