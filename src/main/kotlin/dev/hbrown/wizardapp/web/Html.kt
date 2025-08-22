package dev.hbrown.wizardapp.web

import kotlinx.html.*
import kotlinx.html.stream.createHTML

object Html {
    fun page(titleText: String, content: FlowContent.() -> Unit): String = createHTML().html {
        head {
            meta { attributes["charset"] = "utf-8" }
            meta { attributes["name"] = "viewport"; attributes["content"] = "width=device-width, initial-scale=1" }
            title { +titleText }
            link { rel = "stylesheet"; href = "https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" }
            link { rel = "stylesheet"; href = "https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css" }
            style { unsafe { +".wizard-card{max-width:520px;margin:48px auto}.fa{margin-right:.5rem}" } }
        }
        body {
            div("container") {
                div("wizard-card card shadow-sm") {
                    div("card-body") {
                        h1("h4 mb-4") { +titleText }
                        content()
                    }
                }
                div("text-center text-muted mt-3") { smallFooter() }
            }
            script { unsafe { +"""<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>""" } }
        }
    }

    @HtmlTagMarker
    private fun FlowContent.smallFooter() {
        p {
            span("me-2") { i("fa-regular fa-circle-question") }
            text("Demo wizard")
        }
    }

    fun inputPage(title: String, action: String, label: String, name: String, type: InputType, placeholder: String): String =
        page(title) {
            form(action = action, method = FormMethod.post) {
                div("mb-3") {
                    label(label, name)
                    input(type) {
                        this.name = name
                        this.placeholder = placeholder
                        attributes["required"] = "required"
                        classes = setOf("form-control")
                        attributes["autofocus"] = "autofocus"
                    }
                }
                button(classes = "btn btn-primary") { +"Next" }
            }
            div("mt-3") {
                a(classes = "link-secondary") {
                    href = "/wizard/start"
                    +"Start over"
                }
            }
        }

    private fun FlowContent.label(textValue: String, forId: String) {
        label(classes = "form-label") {
            attributes["for"] = forId
            span("fa-solid fa-pen-to-square fa me-2") {}
            +textValue
        }
    }

    private fun FlowContent.i(cls: String) {
        span(classes = cls) {}
    }
}
