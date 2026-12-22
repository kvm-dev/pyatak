package ru.mykvm.pyatak.base.scanner

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.publicvalue.multiplatform.qrcode.CameraPosition
import org.publicvalue.multiplatform.qrcode.CodeType
import org.publicvalue.multiplatform.qrcode.ScannerWithPermissions

@Composable
fun QrScannerView(
    modifier: Modifier = Modifier,
    isActive: Boolean = true,
    enableTorch: Boolean = false,
    cameraPosition: CameraPosition = CameraPosition.BACK,
    onQrScanned: (String) -> Unit,
    permissionDeniedContent: @Composable BoxScope.(onOpenSettings: () -> Unit) -> Unit = {},
    overlay: @Composable BoxScope.() -> Unit = {}
) {
    var lastScannedCode by remember { mutableStateOf<String?>(null) }

    Box(modifier = modifier.fillMaxSize()) {
        if (isActive) {
            ScannerWithPermissions(
                modifier = Modifier.fillMaxSize(),
                types = listOf(CodeType.QR),
                cameraPosition = cameraPosition,
                enableTorch = enableTorch,
                onScanned = { rawCode ->
                    if (rawCode != lastScannedCode) {
                        lastScannedCode = rawCode
                        onQrScanned(rawCode)
                    }
                    false
                },
                permissionDeniedContent = { permissionState ->
                    permissionDeniedContent {
                        permissionState.goToSettings()
                    }
                }
            )
        }

        overlay()
    }
}