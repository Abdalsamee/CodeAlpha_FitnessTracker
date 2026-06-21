package com.example.fitnesstracker.presentation.statistics

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.fitnesstracker.domain.model.DaySummary
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun WeeklyChart(
    days: List<DaySummary>,
    values: List<Int>,
    accent: Color,
    unit: String,
    modifier: Modifier = Modifier
) {
    var selected by remember { mutableIntStateOf(-1) }
    val maxValue = (values.maxOrNull() ?: 0).coerceAtLeast(1)

    val progress = remember { Animatable(0f) }
    LaunchedEffect(values) {
        progress.snapTo(0f)
        progress.animateTo(1f, tween(durationMillis = 700, easing = FastOutSlowInEasing))
    }

    Column(modifier) {
        val headline = if (selected in values.indices) {
            val d = days[selected].date.format(DateTimeFormatter.ofPattern("EEE, MMM d"))
            "$d · ${"%,d".format(values[selected])} $unit"
        } else {
            "Tap a bar for details"
        }
        Text(
            headline,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(12.dp))

        Canvas(
            Modifier
                .fillMaxWidth()
                .height(180.dp)
                .pointerInput(values) {
                    detectTapGestures { offset ->
                        val slot = size.width / values.size
                        val idx = (offset.x / slot).toInt().coerceIn(0, values.size - 1)
                        selected = if (selected == idx) -1 else idx
                    }
                }
        ) {
            val n = values.size
            if (n == 0) return@Canvas
            val slot = size.width / n
            val barWidth = slot * 0.46f
            values.forEachIndexed { i, v ->
                val frac = v.toFloat() / maxValue
                val h = size.height * frac * progress.value
                val left = i * slot + (slot - barWidth) / 2f
                val top = size.height - h
                val color = if (selected == -1 || selected == i) accent else accent.copy(alpha = 0.28f)
                drawRoundRect(
                    color = color,
                    topLeft = Offset(left, top),
                    size = Size(barWidth, h.coerceAtLeast(3f)),
                    cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
                )
            }
        }

        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth()) {
            days.forEachIndexed { i, day ->
                val isSel = selected == i
                Text(
                    day.date.dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.getDefault()),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isSel) accent else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                )
            }
        }
    }
}