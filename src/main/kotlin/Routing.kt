package com.example

import io.ktor.server.application.*
import io.ktor.server.http.content.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.http.*

fun Application.configureRouting() {
    routing {
        // Якщо хтось зайде на головну сторінку, перекинемо на задачі
        get("/") {
            call.respondRedirect("/tasks")
        }

        // 1. ВІДОБРАЖЕННЯ ЗАДАЧ (GET)
        get("/tasks") {
            val html = buildString {
                append("<html><body>")
                append("<h1>Task Manager</h1>")
                append("<h3>Список задач:</h3>")
                append("<ul>")
                for (task in taskRepository) {
                    append("<li><b>${task.name}</b> [${task.priority}]: ${task.description}</li>")
                }
                append("</ul>")

                append("<hr>")
                append("<h3>Додати нову задачу:</h3>")
                append("<form method='post' action='/tasks'>")
                append("Назва: <input type='text' name='name'><br>")
                append("Опис: <input type='text' name='description'><br>")
                append("Пріоритет: <input type='text' name='priority'><br><br>")
                append("<input type='submit' value='Додати задачу'>")
                append("</form>")
                append("</body></html>")
            }
            call.respondText(html, ContentType.Text.Html)
        }

        // 2. ДОДАВАННЯ ЗАДАЧІ (POST)
        post("/tasks") {
            val formParameters = call.receiveParameters()

            val name = formParameters["name"]
            val description = formParameters["description"]
            val priority = formParameters["priority"]

            if (name.isNullOrBlank() || description.isNullOrBlank() || priority.isNullOrBlank()) {
                call.respondText("Помилка! Заповніть всі поля.", status = HttpStatusCode.BadRequest)
            } else {
                taskRepository.add(Task(name, description, priority))
                call.respondRedirect("/tasks")
            }
        }
    }
}