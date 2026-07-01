package com.cinemax.proai.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.cinemax.proai.domain.model.CameraMode

@Composable
fun CameraScreen(
    viewModel: CameraViewModel
) {
    val state by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        // 1. Preview da Câmera (Placeholder)
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Camera Preview", color = Color.White)
        }

        // 2. Overlays (Histograma, Zebra, etc)
        CameraOverlays(state)

        // 3. Controles Inferiores
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            ModeSelector(
                selectedMode = state.mode,
                onModeSelected = { viewModel.onEvent(CameraEvent.OnModeChange(it)) }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            ShutterButton(
                mode = state.mode,
                onClick = { viewModel.onEvent(CameraEvent.OnShutterClick) }
            )
        }

        // 4. Controles Laterais (ISO, Shutter, Focus)
        ProControls(
            settings = state.settings,
            onIsoChange = { viewModel.onEvent(CameraEvent.OnIsoChange(it)) }
        )
    }
}

@Composable
fun ModeSelector(selectedMode: CameraMode, onModeSelected: (CameraMode) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        CameraMode.values().forEach { mode ->
            TextButton(onClick = { onModeSelected(mode) }) {
                Text(
                    text = mode.name,
                    color = if (mode == selectedMode) Color.Yellow else Color.White
                )
            }
        }
    }
}

@Composable
fun ShutterButton(mode: CameraMode, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(72.dp),
        shape = androidx.compose.foundation.shape.CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = if (mode == CameraMode.VIDEO) Color.Red else Color.White
        )
    ) {}
}

@Composable
fun CameraOverlays(state: CameraUiState) {
    // Implementar Histograma, Nível, etc
}

@Composable
fun ProControls(settings: com.cinemax.proai.domain.model.CameraSettings, onIsoChange: (Int) -> Unit) {
    // Implementar Sliders para ISO, Shutter, etc
}
