package ru.mykvm.pyatak.base.engine.deviceIdProvider

import platform.UIKit.UIDevice

class IosDeviceIdProvider : DeviceIdProvider {
    override fun getDeviceId(): String {
        return UIDevice.currentDevice.identifierForVendor?.UUIDString ?: "unknown_ios_id"
    }
}