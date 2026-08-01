package com.openminis.app.debug

import org.junit.Assert.assertEquals
import org.junit.Test

class LLMRequestLogTest {

    @Test
    fun `redacts common credential headers case insensitively`() {
        val result = LLMRequestLog.redactRequestHeaders(
            mapOf(
                "Authorization" to "Bearer secret",
                "X-API-Key" to "gateway-secret",
                "Cookie" to "session=secret",
                "Content-Type" to "application/json",
            )
        )

        assertEquals("<redacted>", result["Authorization"])
        assertEquals("<redacted>", result["X-API-Key"])
        assertEquals("<redacted>", result["Cookie"])
        assertEquals("application/json", result["Content-Type"])
    }

    @Test
    fun `redacts configured custom API key header`() {
        val result = LLMRequestLog.redactRequestHeaders(
            headers = mapOf(
                "X-Company-Credential" to "company-secret",
                "Accept" to "text/event-stream",
            ),
            additionalSensitiveNames = setOf("x-company-credential"),
        )

        assertEquals("<redacted>", result["X-Company-Credential"])
        assertEquals("text/event-stream", result["Accept"])
    }
}
