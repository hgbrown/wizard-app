package dev.hbrown.wizardapp.web

import dev.hbrown.wizardapp.service.WizardService
import jakarta.servlet.http.HttpSession
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.html.InputType
import kotlinx.html.a
import kotlinx.html.p
import org.springframework.http.MediaType
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseBody
import java.util.*

@Controller
class WizardController(
    private val service: WizardService,
    private val applicationHttpCoroutineScope: CoroutineScope,
) {
    @GetMapping("/", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun root(): String = """<meta http-equiv="refresh" content="0; URL='/wizard/start'"/>"""

    @GetMapping("/wizard/start", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun start(session: HttpSession): String {
        session.setAttribute(WIZARD_ID, UUID.randomUUID().toString())

        return Html.inputPage(
            title = "Step 1 of 4 · First Name",
            action = "/wizard/first-name",
            label = "First Name",
            name = "firstName",
            type = InputType.text,
            placeholder = "Henry",
        )
    }

    @PostMapping("/wizard/first-name")
    fun submitFirst(session: HttpSession, @RequestParam firstName: String): String {
        applicationHttpCoroutineScope.launch {service.submitFirstName(firstName, session.wizardId()) }
        return "redirect:/wizard/last-name"
    }

    @GetMapping("/wizard/last-name", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun lastName(): String = Html.inputPage(
        title = "Step 2 of 4 · Last Name",
        action = "/wizard/last-name",
        label = "Last Name",
        name = "lastName",
        type = InputType.text,
        placeholder = "Brown"
    )

    @PostMapping("/wizard/last-name")
    fun submitLast(session: HttpSession, @RequestParam lastName: String): String {
        applicationHttpCoroutineScope.launch {service.submitLastName(lastName, session.wizardId()) }
        return "redirect:/wizard/email"
    }

    @GetMapping("/wizard/email", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun email(): String = Html.inputPage(
        title = "Step 3 of 4 · Email",
        action = "/wizard/email",
        label = "Email",
        name = "email",
        type = InputType.email,
        placeholder = "henry.g.brown@hey.com"
    )

    @PostMapping("/wizard/email")
    fun submitEmail(session: HttpSession, @RequestParam email: String): String {
        applicationHttpCoroutineScope.launch {service.submitEmail(email, session.wizardId()) }
        return "redirect:/wizard/msisdn"
    }

    @GetMapping("/wizard/msisdn", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun msisdn(): String = Html.inputPage(
        title = "Step 4 of 4 · Mobile Number",
        action = "/wizard/msisdn",
        label = "Mobile Number",
        name = "msisdn",
        type = InputType.tel,
        placeholder = "+27 82 123 4567"
    )

    @PostMapping("/wizard/msisdn")
    fun submitMsisdn(session: HttpSession, @RequestParam msisdn: String): String {
        applicationHttpCoroutineScope.launch {service.submitMsisdn(msisdn, session.wizardId()) }
        return "redirect:/wizard/done"
    }

    @GetMapping("/wizard/done", produces = [MediaType.TEXT_HTML_VALUE])
    @ResponseBody
    fun done(session: HttpSession): String {
        session.removeAttribute(WIZARD_ID)

        return Html.page("Done") {
            p { +"Thanks! Your details are being submitted." }
            a(classes = "btn btn-outline-primary mt-3") {
                href = "/wizard/start"
                +"Start again"
            }
        }
    }

    companion object {
        private const val WIZARD_ID = "WIZARD_ID"
    }

    private fun HttpSession.wizardId(): String = (getAttribute(WIZARD_ID) ?: UUID.randomUUID()).toString()
}
