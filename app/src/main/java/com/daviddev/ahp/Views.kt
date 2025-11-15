package com.daviddev.ahp

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch


@Composable
fun ContentScreen(screenData: ScreenData,paddingValues: PaddingValues= PaddingValues(0.dp)) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        item {
            Image(
                painter = painterResource(id = screenData.imageRes),
                contentDescription = screenData.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = screenData.title,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = screenData.formattedDescription,
                fontSize = 16.sp,
                lineHeight = 24.sp,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Justify
            )
        }
    }
}


@Composable
fun TreeDrawerContent(onItemClick: (String) -> Unit) {
    val expandedCategories = remember { mutableStateMapOf<String, Boolean>() }

    ModalDrawerSheet {
        Column(
            modifier = Modifier
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "Menú",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            menuCategories.forEach { category ->
                when (category) {
                    is MenuNode.SimpleItem -> {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onItemClick(category.screenId) }
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = category.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    is MenuNode.Category -> {
                        val isExpanded = expandedCategories[category.id] ?: false

                        // Categoría principal
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    expandedCategories[category.id] = !isExpanded
                                }
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                                contentDescription = if (isExpanded) "Contraer" else "Expandir",
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = category.title,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }

                        // Items hijos (si está expandido)
                        if (isExpanded) {
                            category.children.forEach { item ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onItemClick(item.screenId) }
                                        .padding(
                                            start = 32.dp,
                                            top = 4.dp,
                                            bottom = 4.dp,
                                            end = 8.dp
                                        ),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "• ${item.title}",
                                        fontSize = 14.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}


@Composable
fun CustomTopAppBar(
    onMenuClick: () -> Unit,
    onQrClick: (() -> Unit)? = null,
    navController: NavController
) {
    val showQrScanner = remember { mutableStateOf(false) }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
    ) {
        // Imagen de fondo
        Image(
            painter = painterResource(id = R.drawable.banner2),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // Overlay semitransparente para mejor legibilidad del texto
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.3f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.3f)
                        )
                    )
                )
        )

        // Contenido del TopAppBar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .background(Color.Transparent),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onMenuClick) {
                Icon(
                    Icons.Filled.Menu,
                    contentDescription = "Menú",
                    tint = Color.White
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Archivo Histórico Provincial.Villa Clara.",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.weight(1f)
            )

            //Spacer(modifier = Modifier.weight(1f))

            // QR scan icon (at right)
            IconButton(
                onClick = {
                   // showQrScanner.value = true
                    navController.navigate("QRRead")
                }
            ) {
                Image(
                    painter = painterResource(id = R.drawable.vectorqr),
                    contentDescription = "Escanear QR",
                    modifier = Modifier.size(30.dp) // Ajusta el tamaño
                )
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainApp() {
    var link by remember { mutableStateOf("") }
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    val startDestination = "screen1";


    // QR navigation state
    var scannedQrCode by remember { mutableStateOf<String?>(null) }
    var showScanner by remember { mutableStateOf(false) }


    // Handle QR navigation after scan
    LaunchedEffect(scannedQrCode) {
        scannedQrCode?.let { code ->
            val matchingScreen = screensList.find { it.id == code }
            if (matchingScreen != null) {
                // Navigate only if we're not there yet
                if ( navController.currentBackStackEntry?.destination?.route != code) {
                    navController.navigate(code)
                    Toast.makeText(
                        context,
                        "Navegando a: ${matchingScreen.title}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            } else {
                Toast.makeText(
                    context,
                    "Pantalla con código QR no encontrada: $code",
                    Toast.LENGTH_SHORT
                ).show()
            }
            scannedQrCode = null // Reset after handling
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            TreeDrawerContent(
                onItemClick = { screenId ->
                    navController.navigate(screenId)
                    scope.launch { drawerState.close() }
                }
            )
        }
    ) {
        Scaffold(
            topBar = {
                CustomTopAppBar(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    },
                    onQrClick = {
                        // This will be called when QR scan simulation is triggered
                        scannedQrCode = "screen2" // Simulate scanning screen2
                    },
                    navController = navController
                )
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = startDestination,
                modifier = Modifier.padding(paddingValues)
            ) {
                screensList.forEach { screen ->
                    composable(screen.id) {
                        ContentScreen(screen,paddingValues)
                    }
                    composable("QRRead") {
                        RequestCameraPermission(navController)
                    }
                }

            }
            //ContentScreen(screensList[0],paddingValues)
        }
    }
}

@Composable
fun ImageButton(
    onClick: () -> Unit,
    text: String,
    imageResId: Int, // Recurso de la imagen de fondo
    modifier: Modifier = Modifier,
    contentDescription: String? = null // Para accesibilidad de la imagen
) {
    Box(
        modifier = Modifier
            .clickable(onClick = onClick)// Hace que todo el Box sea clickeable
            .defaultMinSize(minWidth = 120.dp, minHeight = 48.dp), // Tamaño mínimo similar a un botón
        contentAlignment = Alignment.Center // Centra el texto dentro del Box
    ) {
        // Imagen de Fondo
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = contentDescription, // Opcional, para accesibilidad
            modifier = Modifier.fillMaxSize(), // La imagen llena todo el Box
            contentScale = ContentScale.Crop // O ContentScale.Fit, ContentScale.FillBounds, etc.
            // Crop suele funcionar bien para fondos de botón
        )

        // Overlay semitransparente opcional para mejorar la legibilidad del texto
        // Puedes ajustar o quitar esto según tu imagen y color de texto
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color.Black.copy(alpha = 0.2f), Color.Black.copy(alpha = 0.5f))
                    )
                )
        )

        // Texto del Botón
        Text(
            text = text,
            color = Color.White, // Elige un color que contraste bien con tu imagen
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ImageButtonPreview() {
    // Reemplaza R.drawable.your_background_image con una imagen real de tu proyecto
    // Si no tienes una ahora, puedes usar un color para simularlo para el preview
    // o descargar una imagen de ejemplo y ponerla en res/drawable.
    // Por simplicidad, usaré un color de fondo si no tienes una imagen a mano.
    // val placeholderImageResId = android.R.color.darker_gray // No ideal para Image, mejor una drawable

    // Supongamos que tienes una imagen llamada 'button_bg.jpg' en res/drawable
    // Si no es así, esta línea daría error hasta que la añadas.
    // Para que el preview funcione sin una imagen real, puedes comentar la llamada al botón
    // o crear un drawable simple.

    // Ejemplo de cómo crear un drawable simple para el preview si no tienes imagen:
    // En res/drawable, crea un archivo llamado `placeholder_button_bg.xml`:
    /*
    <shape xmlns:android="http://schemas.android.com/apk/res/android">
        <solid android:color="#888888"/>
        <corners android:radius="4dp"/>
    </shape>
    */
    // Luego usa R.drawable.placeholder_button_bg

    ImageButton(
        onClick = { /* Acción del botón */ },
        text = "Escanear QR",
        imageResId = R.drawable.banner2, // **REEMPLAZA ESTO con tu imagen**
        modifier = Modifier
            .fillMaxWidth() // O un ancho específico .width(200.dp)
            .height(56.dp) // Altura deseada del botón
            .padding(16.dp),
        contentDescription = "Fondo del botón de escanear QR"
    )
}
@Composable
fun LargeRedButton(text:String = "",onClick:()->Unit){

    val brightBrownColor = Color(0xBAE90C0C)
    Button(modifier = Modifier.fillMaxWidth().padding(top=50.dp,start = 10.dp,end = 10.dp), onClick = onClick, colors = ButtonDefaults.buttonColors(containerColor = brightBrownColor ) )
    {Text(text=text)}

}
