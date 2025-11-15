package com.daviddev.ahp

import android.widget.Toast
import androidx.camera.core.ImageAnalysis
import androidx.camera.core.ImageProxy
import androidx.camera.view.LifecycleCameraController
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.mlkit.vision.barcode.BarcodeScanning
import com.google.mlkit.vision.common.InputImage


class BarcodeAnalyzer(
    private val onBarcodeDetected: (String) -> Unit, // Callback cuando se detecta un código
    private val closeCamera: () -> Unit // Función para cerrar la cámara
) : ImageAnalysis.Analyzer {

    private val scanner = BarcodeScanning.getClient()

    override fun analyze(imageProxy: ImageProxy) {
        val mediaImage = imageProxy.image
        if (mediaImage != null) {
            val image = InputImage.fromMediaImage(
                mediaImage,
                imageProxy.imageInfo.rotationDegrees
            )

            scanner.process(image)
                .addOnSuccessListener { barcodes ->
                    for (barcode in barcodes) {
                        barcode.rawValue?.let { qrContent ->
                            onBarcodeDetected(qrContent) // Notifica el contenido
                            closeCamera() // Cierra la cámara
                            return@addOnSuccessListener // Sal del listener
                        }
                    }
                }
                .addOnCompleteListener {
                    imageProxy.close() // Siempre cierra el ImageProxy
                }
        } else {
            imageProxy.close()
        }
    }
}

@Composable
fun QRScannerScreen(
    onQRScanned: (String) -> Unit, // Callback cuando se escanea el QR
    onClose: () -> Unit // Callback para cerrar la pantalla
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var cameraActive by remember { mutableStateOf(true) }

    val cameraController = remember { LifecycleCameraController(context) }

    DisposableEffect(Unit) {
        onDispose {
            cameraController.unbind() // Limpieza al salir
        }
    }

    if (cameraActive) {
        AndroidView(
            factory = { ctx ->
                PreviewView(ctx).apply {
                    controller = cameraController
                    cameraController.bindToLifecycle(lifecycleOwner)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        LaunchedEffect(Unit) {
            cameraController.setImageAnalysisAnalyzer(
                ContextCompat.getMainExecutor(context),
                BarcodeAnalyzer(
                    onBarcodeDetected = { qrContent ->
                        onQRScanned(qrContent)
                        cameraActive = false // Desactiva la cámara
                        onClose() // Cierra la pantalla
                    },
                    closeCamera = {
                        cameraController.unbind() // Detiene la cámara
                    }
                )
            )
        }
    }
}

@Composable
fun QRMainScreen(navController:NavController) {
    var showScanner by remember { mutableStateOf(false) }
    var qrError by remember { mutableStateOf(false) }
    var scannedData by remember { mutableStateOf("") }

    if (showScanner) {
        QRScannerScreen(
            onQRScanned = { data ->
                //ahp://Screen1
                scannedData = data

                if (scannedData.startsWith("ahp://") and (scannedData.substringAfter("ahp://").startsWith("screen")))
                    navController.navigate(scannedData.substring(6))
                else
                    qrError = true

            },
            onClose = {
                showScanner = false
            }
        )
    }
else {
        Column {
          /*  val brightBrownColor = Color(0xBAE90C0C)
            //Text("\n\n\n\n\nÚltimo QR escaneado: $scannedData",Modifier.padding(20.dp) )
           Button(modifier = Modifier.fillMaxWidth().padding(top=50.dp), onClick = { showScanner = true }, colors = ButtonDefaults.buttonColors(containerColor = brightBrownColor ) )
           {Text(text="Toque para abrir Cámara")}
           */
            LargeRedButton("Abrir Cámara",{ showScanner = true })
            if (qrError){
                qrError=false
                val context = LocalContext.current
                Toast.makeText(context, "QR Inválido", Toast.LENGTH_LONG).show()

            }
        }

    }


   /*  else {
        badQR = true
        showScanner = false
       */
}


@kotlin.OptIn(ExperimentalPermissionsApi::class)
@Composable
fun RequestCameraPermission(navController: NavController) {
    val permissionState = rememberPermissionState(android.Manifest.permission.CAMERA)
    LaunchedEffect(Unit) {
        permissionState.launchPermissionRequest()
    }
    if (permissionState.status.isGranted) {
        QRMainScreen(navController)
    } else {
        LargeRedButton("Se necesita permiso de cámara",{})

        /*
        val brightBrownColor = Color(0xBAE90C0C)
        Button(modifier = Modifier.fillMaxWidth().padding(top=50.dp), onClick = {  }, colors = ButtonDefaults.buttonColors(containerColor = brightBrownColor ) )
        {Text(text="Se necesita permiso de cámara")}
        */

    }
}
