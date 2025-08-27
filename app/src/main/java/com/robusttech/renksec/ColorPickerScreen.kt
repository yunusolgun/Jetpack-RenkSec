package com.robusttech.renksec

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.robusttech.renksec.ui.theme.pastelRenkListesi
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColorPickerScreen(
    onBack: () -> Unit,
    onColorSelected: (Color) -> Unit
) {
    val colors = pastelRenkListesi

    var selectedIndex = remember { mutableStateOf<Int?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Renk seçiniz") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Geri")
                    }
                }
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            //columns = GridCells.Adaptive(minSize = 100.dp),
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(36.dp),
            verticalArrangement = Arrangement.spacedBy(36.dp)
        ) {
            items(colors.size) { index ->
                val isSelected = selectedIndex.value == index
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .aspectRatio(1f) // kare → daire
                        .clip(CircleShape)
                        .background(colors[index])
                        .border(
                            width = if (isSelected) 10.dp else 0.dp,
                            color = if (isSelected) Color.Red else Color.Transparent,
                            shape = CircleShape
                        )
                        .clickable {
                            selectedIndex.value = index
                            onColorSelected(colors[index]) // sadece bildir, kaydı yukarıda yapıyoruz
                        }
                )
            }
        }
    }
}
