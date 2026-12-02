package com.zhanwei_david.movieapp.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.zhanwei_david.movieapp.R
import com.zhanwei_david.movieapp.data.model.Movie
import com.zhanwei_david.movieapp.ui.components.MovieItem
import com.zhanwei_david.movieapp.ui.components.SerieItem
import com.zhanwei_david.movieapp.ui.preview.movies
import com.zhanwei_david.movieapp.data.model.Serie
import com.zhanwei_david.movieapp.ui.theme.MovieAppTheme

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = viewModel(),
    onMovieClick: (Movie) -> Unit
) {
    HomeContent(
        state = viewModel.state,
        selectedCategory = viewModel.selectedCategory,
        onCategorySelected = viewModel::selectCategory,
        onRetry = viewModel::retry,
        onMovieClick = onMovieClick
    )
}

// Separar el estado permite previsualizar y probar la pantalla sin conectarse a TMDB.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun HomeContent(
    state: UiState,
    selectedCategory: HomeCategory,
    onCategorySelected: (HomeCategory) -> Unit,
    onRetry: () -> Unit,
    onMovieClick: (Movie) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Movies App")
                },
                // TopAppBar alinea las acciones con el título y respeta la barra de estado.
                actions = {
                    Row(
                        modifier = Modifier.padding(end = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = selectedCategory == HomeCategory.Movies,
                            onClick = { onCategorySelected(HomeCategory.Movies) },
                            label = { Text(stringResource(R.string.category_movies)) }
                        )
                        FilterChip(
                            selected = selectedCategory == HomeCategory.Series,
                            onClick = { onCategorySelected(HomeCategory.Series) },
                            label = { Text(stringResource(R.string.category_series)) }
                        )
                    }
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            when {
                // El ViewModel entrega el estado de la pestaña seleccionada.
                state.isLoading -> CircularProgressIndicator()

                state.errorMessage != null -> Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(stringResource(state.errorMessage))

                    Button(onClick = onRetry) {
                        Text(stringResource(R.string.retry))
                    }
                }

                selectedCategory == HomeCategory.Series && state.series.isEmpty() ->
                    Text(stringResource(R.string.series_empty))

                selectedCategory == HomeCategory.Movies && state.movies.isEmpty() ->
                    Text(stringResource(R.string.movies_empty))

                else -> LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    when (selectedCategory) {
                        HomeCategory.Movies -> items(state.movies, key = { it.id }) { movie ->
                            MovieItem(
                                movie = movie,
                                onClick = onMovieClick
                            )
                        }
                        HomeCategory.Series -> items(state.series, key = { it.id }) { SerieItem(it) }
                    }
                }
            }
        }
    }
}



@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun HomeScreenPreview() {
    // La vista previa interactiva recuerda la selección sin conectarse a TMDB.
    var category by remember { mutableStateOf(HomeCategory.Movies) }
    MovieAppTheme {
        HomeContent(
            state = UiState(
                movies = movies,
                series = listOf(
                    Serie(1, "Serie de ejemplo", null, "")
                )
            ),
            selectedCategory = category,
            onCategorySelected = { category = it },
            onRetry = {},
            onMovieClick = {}
        )
    }
}
