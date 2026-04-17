package com.example.exploracioncomponentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                ComponentsScreen()
            }
        }
    }
}

@Composable
fun ComponentsScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Exploración de componentes",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item {
            Text(
                text = "Contenedores",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item { LazyColumnExample() }
        item { LazyRowExample() }

        item {
            Text(
                text = "Controles",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        item { CardExample() }
        item { CheckboxExample() }
        item { FloatingActionButtonExample() }
        item { IconExample() }
        item { ImageExample() }
        item { ProgressBarExample() }
        item { RadioButtonExample() }
        item { SliderExample() }
        item { SpacerExample() }
        item { SwitchExample() }
        item { OutlinedTextFieldExample() }
        item { DividerExample() }
    }
}

@Composable
fun LazyColumnExample() {
    Column {
        Text("LazyColumn", fontWeight = FontWeight.Bold)

        LazyColumn(
            modifier = Modifier.height(100.dp)
        ) {
            items(listOf("Elemento 1", "Elemento 2", "Elemento 3")) { item ->
                Text(item)
            }
        }
    }
}

@Composable
fun LazyRowExample() {
    Column {
        Text("LazyRow", fontWeight = FontWeight.Bold)

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listOf("A", "B", "C", "D")) { item ->
                Box(
                    modifier = Modifier
                        .background(Color.LightGray)
                        .padding(16.dp)
                ) {
                    Text(item)
                }
            }
        }
    }
}

@Composable
fun CardExample() {
    Column {
        Text("Card", fontWeight = FontWeight.Bold)

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Este es un ejemplo de Card",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Composable
fun CheckboxExample() {
    var checked by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Checkbox", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(16.dp))
        Checkbox(
            checked = checked,
            onCheckedChange = { checked = it }
        )
    }
}

@Composable
fun FloatingActionButtonExample() {
    Column {
        Text("FloatingActionButton", fontWeight = FontWeight.Bold)

        FloatingActionButton(onClick = { }) {
            Text("+")
        }
    }
}

@Composable
fun IconExample() {
    Column {
        Text("Icon", fontWeight = FontWeight.Bold)

        Icon(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Icono",
            modifier = Modifier.size(40.dp)
        )
    }
}

@Composable
fun ImageExample() {
    Column {
        Text("Image", fontWeight = FontWeight.Bold)

        Image(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),
            contentDescription = "Imagen",
            modifier = Modifier.size(80.dp)
        )
    }
}

@Composable
fun ProgressBarExample() {
    Column {
        Text("ProgressBar", fontWeight = FontWeight.Bold)
        LinearProgressIndicator(progress = { 0.6f })
    }
}

@Composable
fun RadioButtonExample() {
    var selected by remember { mutableStateOf(true) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("RadioButton", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(16.dp))
        RadioButton(
            selected = selected,
            onClick = { selected = !selected }
        )
    }
}

@Composable
fun SliderExample() {
    var sliderPosition by remember { mutableStateOf(0.5f) }

    Column {
        Text("Slider", fontWeight = FontWeight.Bold)

        Slider(
            value = sliderPosition,
            onValueChange = { sliderPosition = it }
        )
    }
}

@Composable
fun SpacerExample() {
    Column {
        Text("Spacer", fontWeight = FontWeight.Bold)
        Text("Texto arriba")
        Spacer(modifier = Modifier.height(20.dp))
        Text("Texto abajo")
    }
}

@Composable
fun SwitchExample() {
    var checked by remember { mutableStateOf(false) }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("Switch", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(16.dp))
        Switch(
            checked = checked,
            onCheckedChange = { checked = it }
        )
    }
}

@Composable
fun OutlinedTextFieldExample() {
    var text by remember { mutableStateOf("") }

    Column {
        Text("OutlinedTextField", fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Escribe aquí") }
        )
    }
}

@Composable
fun DividerExample() {
    Column {
        Text("Divider", fontWeight = FontWeight.Bold)
        HorizontalDivider()
    }
}

@Preview(showBackground = true)
@Composable
fun ComponentsPreview() {
    MaterialTheme {
        ComponentsScreen()
    }
}