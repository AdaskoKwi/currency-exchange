package com.example.currencyexhange.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp

@Composable
fun RotatingButton(rotated: MutableState<Boolean>) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (rotated.value) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "iconRotation"
    )

    Button(onClick = {rotated.value = !rotated.value} ) {
        Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = "Direction button",
            modifier = Modifier
                .padding(4.dp)
                .graphicsLayer {
                    rotationZ = rotationAngle
                }
        )
    }
}