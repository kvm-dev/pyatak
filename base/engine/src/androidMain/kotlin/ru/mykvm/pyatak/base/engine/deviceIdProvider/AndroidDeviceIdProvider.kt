package ru.mykvm.pyatak.base.engine.deviceIdProvider

import android.annotation.SuppressLint
import android.content.Context
import android.provider.Settings

class AndroidDeviceIdProvider(
    private val context: Context
) : DeviceIdProvider {
    @SuppressLint("HardwareIds")
    override fun getDeviceId(): String {
        return Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ANDROID_ID
        ) ?: "unknown_android_id"
    }
}