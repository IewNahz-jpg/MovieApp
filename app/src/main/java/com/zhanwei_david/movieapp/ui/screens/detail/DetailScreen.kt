package com.zhanwei_david.movieapp.ui.screens.detail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme
import com.zhanwei_david.movieapp.ui.preview.movies
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.ui.graphics.vector.ImageVector
import com.zhanwei_david.movieapp.data.model.Detail

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    detail: Detail,
    onBack: () -> Unit,
    onFav: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = detail.name)
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text(
                            text = "←",
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onFav) {
                        Icon(
                            Icons.Default.FavoriteBorder,
                            contentDescription = "Favorite")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            // 1. Banner con movie.poster
            AsyncImage(
                model = detail.backdrop,
                contentDescription = detail.name,
                placeholder = painterResource(R.drawable.ic_launcher_foreground),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f) // Proporción panorámica como en el dibujo
            )

            // 2. Descripción de la película
            Text(
                text = detail.description, // Asegúrate de que tu clase Movie tenga esta propiedad
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun DetailScreenPreview() {
    MovieAppTheme {
        DetailScreen(
            detail = Detail(
                id = TODO(),
                name = TODO(),
                backdrop = TODO(),
                description = TODO(),
                budget = TODO(),
                stars = TODO(),
                OgLanguage = TODO(),
                favorite = TODO()
            ),
            onBack = {},
            onFav = {}
        )
    }
}