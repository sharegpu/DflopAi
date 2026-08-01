package com.openminis.app.data

import com.openminis.app.data.model.DEFAULT_API_KEY_HEADER
import com.openminis.app.data.model.buildApiKeyHeaderValue
import com.openminis.app.data.model.isValidApiKeyHeaderName
import com.openminis.app.data.model.isValidApiKeyScheme
import com.openminis.app.data.model.isAuthorizationApiKeyHeader
import com.openminis.app.data.model.normalizedApiKeyHeaderName
import com.openminis.app.data.model.normalizedApiKeyScheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ProviderApiKeyAuthTest {
    @Test
    fun `validates HTTP header token syntax`() {
        assertTrue(isValidApiKeyHeaderName("Authorization"))
        assertTrue(isValidApiKeyHeaderName("x-api-key"))
        assertFalse(isValidApiKeyHeaderName("x api key"))
        assertFalse(isValidApiKeyHeaderName("x-api-key: injected"))
        assertFalse(isValidApiKeyHeaderName("x-api-key\r\nInjected"))
        assertFalse(isValidApiKeyHeaderName("Host"))
        assertFalse(isValidApiKeyHeaderName("Content-Length"))
        assertFalse(isValidApiKeyHeaderName("x".repeat(257)))
    }

    @Test
    fun `normalizes invalid header to safe default`() {
        assertEquals(DEFAULT_API_KEY_HEADER, normalizedApiKeyHeaderName("bad header"))
        assertEquals("x-api-key", normalizedApiKeyHeaderName(" x-api-key "))
    }

    @Test
    fun `validates and normalizes API key scheme`() {
        assertTrue(isValidApiKeyScheme("Bearer"))
        assertTrue(isValidApiKeyScheme(""))
        assertFalse(isValidApiKeyScheme("Bearer injected"))
        assertFalse(isValidApiKeyScheme("Bearer\r\nInjected"))
        assertFalse(isValidApiKeyScheme("x".repeat(65)))
        assertEquals("Bearer", normalizedApiKeyScheme("Bearer injected"))
        assertEquals("", normalizedApiKeyScheme(""))
    }

    @Test
    fun `builds prefixed and raw key values`() {
        assertEquals("Bearer secret", buildApiKeyHeaderValue("secret", "Bearer"))
        assertEquals("Token secret", buildApiKeyHeaderValue("secret", " Token "))
        assertEquals("secret", buildApiKeyHeaderValue("secret", ""))
    }

    @Test
    fun `recognizes only Authorization as redirect-safe auth header`() {
        assertTrue(isAuthorizationApiKeyHeader("authorization"))
        assertTrue(isAuthorizationApiKeyHeader(" Authorization "))
        assertFalse(isAuthorizationApiKeyHeader("x-api-key"))
    }
}
