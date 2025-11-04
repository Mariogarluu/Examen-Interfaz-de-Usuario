package com.turingalan.examen.ui.search

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.BiasAlignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SearchScreen(
    modifier: Modifier = Modifier,
    onSearchClicked: () -> Unit
) {
    Row (modifier = Modifier.padding(vertical = 80.dp)){
        Text("Hola")
    }
    HorizontalDivider(
        thickness = 1.dp,
        modifier = Modifier.padding(horizontal = 10.dp)
    )
    Row(
        modifier = Modifier.padding(vertical = 105.dp)

    ){
        Button(
            onClick = { onSearchClicked() },
            modifier = Modifier.weight(1f)
        ) {
            Text(text = "Buscar")
        }
    }
}
