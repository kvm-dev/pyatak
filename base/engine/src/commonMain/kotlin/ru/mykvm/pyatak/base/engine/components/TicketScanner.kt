package ru.mykvm.pyatak.base.engine.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.painterResource
import ru.mykvm.pyatak.base.engine.ComposeResources.Res
import ru.mykvm.pyatak.base.engine.ComposeResources.authorizationBackground
import ru.mykvm.pyatak.base.scanner.QrScannerView

@Composable
fun TicketScanner(
    modifier: Modifier = Modifier,
    isActive: Boolean = true,
    titleText: String = "Предъявите билет",
    scannerSize: Dp = 220.dp,
    onTicketScanned: (String) -> Unit,
    onCloseClick: () -> Unit
) {
    var isTorchEnabled by remember { mutableStateOf(false) }

    Box(modifier = modifier.fillMaxSize()) {
        // 1. Фоновая картинка прямо из ресурсов :base:engine
        Image(
            painter = painterResource(Res.drawable.authorizationBackground),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // 2. Центральная колонка: текст сверху + окошко камеры по центру
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = titleText,
                color = Color.White,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .background(
                        color = Color.Black.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(horizontal = 20.dp, vertical = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Окошко сканера строго по центру
            Box(
                modifier = Modifier
                    .size(scannerSize)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.Black)
                    .border(
                        width = 3.dp,
                        color = Color.White,
                        shape = RoundedCornerShape(24.dp)
                    )
            ) {
                QrScannerView(
                    modifier = Modifier.fillMaxSize(),
                    isActive = isActive,
                    enableTorch = isTorchEnabled,
                    onQrScanned = onTicketScanned,
                    permissionDeniedContent = { onOpenSettings ->
                        CompactCameraPermissionStub(onOpenSettings = onOpenSettings)
                    }
                )
            }
        }

        // 3. Кнопка закрытия (слева сверху)
        IconButton(
            onClick = onCloseClick,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(24.dp)
                .background(Color.Black.copy(alpha = 0.5f), CircleShape)
        ) {
            Text(text = "✕", color = Color.White)
        }

        // 4. Кнопка фонарика (справа сверху)
        IconButton(
            onClick = { isTorchEnabled = !isTorchEnabled },
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(24.dp)
                .background(
                    color = if (isTorchEnabled) Color.White else Color.Black.copy(alpha = 0.5f),
                    shape = CircleShape
                )
        ) {
            Text(
                text = "🔦",
                color = if (isTorchEnabled) Color.Black else Color.White
            )
        }
    }
}

@Composable
private fun CompactCameraPermissionStub(
    onOpenSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Нет доступа к камере",
            color = Color.White,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = onOpenSettings) {
            Text("Настройки", style = MaterialTheme.typography.labelSmall)
        }
    }
}