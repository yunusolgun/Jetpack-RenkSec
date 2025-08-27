package com.robusttech.renksec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.robusttech.renksec.ui.theme.RenkSecTheme
import com.robusttech.renksec.ui.theme.pastelRenkListesi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RenkSecTheme {
//                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    Greeting(
//                        name = "Android",
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                }

                MyApp()
            }
        }
    }
}




@Composable
fun MyApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController)
        }
        composable("colorPicker") {
            ColorPickerScreen(
                onBack = { navController.popBackStack() },
                onColorSelected = { color: Color ->
                    // Color -> Long (Bundle uyumlu)
                    val colorLong: Long = color.value.toLong()
                    navController.previousBackStackEntry
                        ?.savedStateHandle
                        ?.set("selectedColor", colorLong)
                    navController.popBackStack()
                }
            )
        }
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    val selectedColorState = navController.currentBackStackEntry
        ?.savedStateHandle
        ?.getStateFlow<Long?>("selectedColor", null)
        ?.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Ana Sayfa") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(onClick = { navController.navigate("colorPicker") }) {
                Text("Renk Seç")
            }

            Spacer(Modifier.height(20.dp))

            Text("Seçilen Renk:")
            selectedColorState?.value?.let { savedLong ->
                val color = Color(savedLong.toULong())
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            } ?: Text("—")
        }
    }
}




@Composable
fun ColoredCirclesGrid() {

    var selectedIndex = remember { mutableStateOf<Int?>(null) }

    val colors = pastelRenkListesi

    Column(modifier = Modifier.fillMaxSize()) {
        Text(
            text = "Renk seçiniz",
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            style = MaterialTheme.typography.titleLarge
        )


        LazyVerticalGrid (
            columns = GridCells.Adaptive(minSize = 100.dp),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(36.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(colors.size) { index ->
                val isSelected = selectedIndex.value == index
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(colors[index])
                        .border(
                            width = if (isSelected) 10.dp else 0.dp,
                            color = if (isSelected) Color.Red else Color.Transparent,
                            shape = CircleShape
                        )
                        .clickable {
                            selectedIndex.value = index
                        }
                )
            }
        }

    }


}
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RenkSecTheme {
        MyApp()
    }
}