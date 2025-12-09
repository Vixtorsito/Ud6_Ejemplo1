package com.example.ud6_ejemplo1.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ud6_ejemplo1.PantallaDatos
import com.example.ud6_ejemplo1.R
enum class Pantallas(@StringRes val titulo: Int) {
    PantallaDatos(titulo = R.string.pantalla_datos),
    PantallaPeliculas(titulo = R.string.pantalla_peliculas),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Navegacion(modifier: Modifier = Modifier){

    val navController = rememberNavController()

    val viewModel: StarWarsViewModel = viewModel()

    val backStackEntry by navController.currentBackStackEntryAsState()

    val pantallaActual = Pantallas.valueOf(
        backStackEntry?.destination?.route ?: Pantallas.PantallaDatos.name
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(id = pantallaActual.titulo)) },
                navigationIcon = {
                    if (pantallaActual != Pantallas.PantallaDatos) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Atrás")
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Pantallas.PantallaDatos.name,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = Pantallas.PantallaDatos.name) {
                PantallaDatos(
                    //viewModel = viewModel,
                    onListarPeliculas = {
                        navController.navigate(Pantallas.PantallaPeliculas.name)
                    }
                )
            }

            composable(route = Pantallas.PantallaPeliculas.name) {
                PantallaPeliculas(
                    //viewModel = viewModel,
                )
            }
        }
    }
}