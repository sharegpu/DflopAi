# DflopAi third-party OpenAI-compatible gateway build

DflopAi adds configurable API-key authentication for Android OpenAI provider
instances. It is based on OpenMinis and distributed under GPLv3.

## Configure in the app

1. Open Settings, then Providers, then Add Provider.
2. Choose OpenAI and API Key.
3. Enter the gateway base URL.
4. Keep `Auto-append /v1` enabled when the gateway exposes `/v1/models` and
   `/v1/chat/completions`; disable it when the supplied base already includes
   the complete path prefix.
5. Select Chat Completions or Responses API to match the gateway.
6. Set API key authentication:
   - Standard: header `Authorization`, prefix `Bearer`.
   - Raw key: header `x-api-key` (or the gateway's header), empty prefix.
   - Custom prefix: header `Authorization`, prefix such as `Token`.

The API key remains in Android encrypted preferences. Only the header name and
prefix are stored in the provider database. Debug request logs redact common
credential headers and the configured custom API-key header.

## Compatibility

- Android 8.0 / API 26 or newer.
- ARM64 devices only (`arm64-v8a`).
- Root is not required. The Linux shell uses a PRoot user-space sandbox.
- Shizuku or root is optional and only affects privileged Android operations.

This local release build is signed with the Android debug certificate and uses
the same package ID as upstream
(`com.openminis.app`) but a different signing key. It cannot update an official
installation in place; export any needed data and uninstall the official app
first.
