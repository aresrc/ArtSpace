package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArtSpaceTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ArtSpaceApp()
                }
            }
        }
    }
}

// ---------- Modelo & datos ----------
data class Artwork(
    val title: String,
    val artist: String,
    val year: String,
    @DrawableRes val imageRes: Int
)

private val sampleArtworks = listOf(
    Artwork(
        title = "Obra 1",
        artist = "Artista Uno",
        year = "1889",
        imageRes = R.drawable.art_1
    ),
    Artwork(
        title = "Obra 2",
        artist = "Artista Dos",
        year = "1907",
        imageRes = R.drawable.art_2
    ),
    Artwork(
        title = "Obra 3",
        artist = "Artista Tres",
        year = "1931",
        imageRes = R.drawable.art_3
    )
)

// ---------- UI principal ----------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArtSpaceApp(
    artworks: List<Artwork> = sampleArtworks
) {
    var index by rememberSaveable { mutableStateOf(0) }
    val total = artworks.size
    val current = artworks[index]

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Art Space", fontWeight = FontWeight.SemiBold) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Marco de la "obra" (imagen)
            Card(
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f, fill = true)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = current.imageRes),
                        contentDescription = current.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }
            }

            // Ficha con título / autor / año
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = current.title,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${current.artist} (${current.year})",
                        fontSize = 16.sp
                    )
                    Text(
                        text = "Obra ${index + 1} de $total",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Controles Anterior / Siguiente
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { index = (index - 1 + total) % total },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Anterior", textAlign = TextAlign.Center)
                }
                Button(
                    onClick = { index = (index + 1) % total },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Siguiente", textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun ArtSpaceTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) darkColorScheme() else lightColorScheme()
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}

@Preview(showBackground = true, name = "Light")
@Composable
private fun PreviewLight() {
    ArtSpaceTheme(darkTheme = false) { ArtSpaceApp() }
}

@Preview(showBackground = true, name = "Dark")
@Composable
private fun PreviewDark() {
    ArtSpaceTheme(darkTheme = true) { ArtSpaceApp() }
}
