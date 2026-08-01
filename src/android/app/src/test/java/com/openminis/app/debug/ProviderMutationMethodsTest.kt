package com.openminis.app.debug

import com.openminis.app.data.model.ProviderCredential
import com.openminis.app.data.model.ProviderInstance
import com.openminis.app.data.model.ProviderType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ProviderMutationMethodsTest {

    @Test
    fun `OpenAI probe does not force v1 when suffix is disabled`() {
        val instance = openAIInstance(
            customBaseURL = "https://gateway.example/api",
            appendV1Suffix = false,
        )

        assertEquals(
            "https://gateway.example/api/models",
            ProviderMutationMethods.openAIModelsProbeURL(instance),
        )
    }

    @Test
    fun `OpenAI probe uses effective v1 base when suffix is enabled`() {
        val instance = openAIInstance(
            customBaseURL = "https://gateway.example/api",
            appendV1Suffix = true,
        )

        assertEquals(
            "https://gateway.example/api/v1/models",
            ProviderMutationMethods.openAIModelsProbeURL(instance),
        )
    }

    @Test
    fun `Azure OpenAI skips unsupported provider-level models probe`() {
        val instance = openAIInstance(
            customBaseURL = "https://resource.openai.azure.com?api-version=2025-04-01-preview",
            appendV1Suffix = false,
            azureMode = true,
        )

        assertNull(ProviderMutationMethods.openAIModelsProbeURL(instance))
    }

    private fun openAIInstance(
        customBaseURL: String,
        appendV1Suffix: Boolean,
        azureMode: Boolean = false,
    ) = ProviderInstance(
        id = "test-openai",
        label = "Test OpenAI",
        providerType = ProviderType.openAI,
        credentialType = ProviderCredential.apiKey,
        customBaseURL = customBaseURL,
        appendV1Suffix = appendV1Suffix,
        azureMode = azureMode,
    )
}
