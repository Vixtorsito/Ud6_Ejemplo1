package com.example.ud6_ejemplo1

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ud6_ejemplo1.modelo.Respuesta
import com.example.ud6_ejemplo1.ui.StarWarsViewModel
import com.example.ud6_ejemplo1.ui.StarwarsUIState

@Composable
fun PantallaDatos(
    modifier: Modifier = Modifier,
    viewModel: StarWarsViewModel = viewModel()
) {
    val starwarsUIState = viewModel.starwarsUIState

    when(starwarsUIState) {
        is StarwarsUIState.Exito -> PantallaExito(
            respuesta = starwarsUIState.respuesta,
            modifier = modifier.fillMaxWidth()
        )
        is StarwarsUIState.Cargando ->  PantallaCargando(modifier = modifier.fillMaxSize())
        is StarwarsUIState.Error ->  PantallaError(modifier = modifier.fillMaxSize())
    }
}

@Composable
fun PantallaExito(
    respuesta: Respuesta,
    modifier: Modifier = Modifier
){
    LazyColumn(modifier = modifier) {
        items(respuesta.resultados) { nave ->
            Card(
                modifier = Modifier
                    .padding(8.dp)
                    .clickable(onClick = {})
            ){
                Column(
                    modifier= Modifier.fillMaxWidth()
                ){
                    Text(
                        text = nave.nombre
                    )
                    Text(
                        text = nave.longitud
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaCargando(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.cargando),
        contentDescription = stringResource(R.string.cargando)
    )
}

@Composable
fun PantallaError(modifier: Modifier = Modifier) {
    Image(
        modifier = modifier.size(200.dp),
        painter = painterResource(R.drawable.error),
        contentDescription = stringResource(R.string.error_de_conexion)
    )
}