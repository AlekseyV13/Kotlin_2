package com.example

import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import io.ktor.server.testing.*
import kotlin.test.*

class ApplicationTest {
    @Test
    fun testRoot() = testApplication {
        application {
            // Підключаємо нашу маршрутизацію до тесту
            configureRouting()
        }

        // Робимо тестовий запит на сторінку /tasks
        val response = client.get("/tasks")

        // 1. Перевіряємо, що сервер відповів "ОК" (код 200)
        assertEquals(HttpStatusCode.OK, response.status)

        // 2. Перевіряємо, що на сторінці є заголовок "Task Manager"
        val responseText = response.bodyAsText()
        assertTrue(responseText.contains("Task Manager"))
    }
}