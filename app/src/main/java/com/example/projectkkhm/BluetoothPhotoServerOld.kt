package com.example.projectkkhm

import android.content.Context

class BluetoothPhotoServerOld(
    private val context: Context,
    private val onSaved: (String) -> Unit,
    private val onError: (Throwable) -> Unit
) {
    @Volatile private var running = false

    fun start() { running = true /* TODO: 실제 수신 로직 */ }

    fun stop() { running = false }
}
