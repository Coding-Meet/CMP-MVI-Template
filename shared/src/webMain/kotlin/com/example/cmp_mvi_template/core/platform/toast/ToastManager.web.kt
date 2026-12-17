package com.example.cmp_mvi_template.core.platform.toast

import com.example.cmp_mvi_template.core.utility.AppLogger

internal class WebToastManager : ToastManagerFactory {
    override fun showToast(message: String, toastDuration: ToastDuration) {
        AppLogger.d(tag = "WebToast") { message }
    }
}

actual fun toastManager(): ToastManagerFactory = WebToastManager()
