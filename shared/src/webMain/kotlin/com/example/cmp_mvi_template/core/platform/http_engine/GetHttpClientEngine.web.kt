package com.example.cmp_mvi_template.core.platform.http_engine

import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.engine.js.Js

actual fun getHttpClientEngine(): HttpClientEngine {
    return Js.create()
}
