package com.example.streamflix.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FileDownload
import androidx.compose.material.icons.outlined.PlayCircleFilled
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.streamflix.ui.theme.*
import com.example.streamflix.models.*


@Composable
fun HomeScreen() {
    // Datos de prueba
    val channels = listOf(
        Channel("Disney", "https://i.pinimg.com/736x/a8/cb/de/a8cbdef0355ad508eb90b6b6143a0fa1.jpg"),
        Channel("Pixar", "https://static.wikia.nocookie.net/closinglogogroup/images/b/b4/PIXAR_1995_LOGO_HD.png/revision/latest/scale-to-width-down/1000?cb=20160603114734"),
        Channel("Marvel", "https://i.pinimg.com/736x/99/34/54/99345487b56aba20715862693824872f.jpg")
    )

    val newMovies = listOf(
        Movie("Cars", "1h 22m", "9.5", "https://i.pinimg.com/736x/60/df/bf/60dfbfe7a8764e7ea685c267587c1017.jpg"),
        Movie("Moana 2", "1h 43m", "8.5", "https://m.media-amazon.com/images/I/81rJElYBxPL._AC_SY300_SX300_QL70_FMwebp_.jpg"),
        Movie("Encanto", "1h 39m", "9.5", "https://m.media-amazon.com/images/I/81mvxMI7xSL._AC_SY300_SX300_QL70_FMwebp_.jpg")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight)
            .verticalScroll(rememberScrollState()) // Permite scroll vertical
    ) {
        // --- PASO 3: HEADER ---
        TopHeader()

        // --- PASO 4: BANNER PRINCIPAL ---
        MainBanner()

        // --- SECCIÓN CANALES ---
        SectionHeader(title = "Channel")
        LazyRow(
            contentPadding = PaddingValues(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(channels) { channel -> ChannelCard(channel) }
        }

        // --- SECCIÓN NUEVOS ---
        SectionHeader(title = "New")
        LazyRow(
            contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 100.dp), // Espacio para que el BottomNav no tapetape
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(newMovies) { movie -> MovieCard(movie) }
        }
    }
}

@Composable
fun TopHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar circular
        AsyncImage(
            model = "https://ui-avatars.com/api/?name=User",
            contentDescription = "Profile",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .clickable { /* Aquí abriremos el Drawer después */ }
        )

        // Logo Texto
        Text(
            text = "StreamFlix",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.ExtraBold,
            color = PrimaryBlue
        )

        // Icono Descarga
        Icon(
            imageVector = Icons.Outlined.FileDownload,
            contentDescription = "Downloads",
            modifier = Modifier.size(28.dp),
            tint = Color.Black
        )
    }
}

@Composable
fun MainBanner() {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(horizontal = 20.dp),
        shape = RoundedCornerShape(24.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Box {
            AsyncImage(
                model = "https://m.media-amazon.com/images/I/81-667oSzwL._SX355_.jpg",
                contentDescription = "Luca Banner",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
            // Icono de play sobre el banner
            Icon(
                imageVector = Icons.Outlined.PlayCircleFilled,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.8f),
                modifier = Modifier
                    .size(50.dp)
                    .align(Alignment.Center)
            )
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        Text(text = "See all", fontSize = 14.sp, color = Color.Gray)
    }
}

@Composable
fun ChannelCard(channel: Channel) {
    Surface(
        modifier = Modifier
            .width(100.dp)
            .height(60.dp),
        color = Color.White,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        AsyncImage(
            model = channel.logoUrl, // puede ser R.drawable.xxx o "file:///android_asset/..."
            contentDescription = channel.name,
            modifier = Modifier.fillMaxSize(), // 🔥 clave
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun MovieCard(movie: Movie) {
    Column(modifier = Modifier.width(160.dp)) {
        Card(
            shape = RoundedCornerShape(24.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
        ) {
            AsyncImage(
                model = movie.imageUrl,
                contentDescription = movie.title,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = movie.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = movie.duration, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "⭐ ${movie.rating}", fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}