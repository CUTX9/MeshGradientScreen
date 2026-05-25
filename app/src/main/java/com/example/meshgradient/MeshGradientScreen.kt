package com.example.meshgradient

import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.meshgradient.ui.theme.MeshGradientTheme
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

private data class Blob(
    val baseX: Float,
    val baseY: Float,
    val radiusRatio: Float,
    val color: Color,
    val speedX: Float,
    val speedY: Float,
    val offsetX: Float,
    val offsetY: Float,
    val phase: Float
)

private val BLOBS = listOf(
    Blob(0.20f, 0.25f, 0.55f, Color(0xFF7828C8), 0.0008f, 0.0006f, 0.12f, 0.10f, 0.0f),
    Blob(0.75f, 0.15f, 0.50f, Color(0xFFC83CFF), 0.0012f, 0.0009f, 0.15f, 0.08f, 1.3f),
    Blob(0.50f, 0.65f, 0.55f, Color(0xFF5014B4), 0.0007f, 0.0010f, 0.10f, 0.14f, 2.6f),
    Blob(0.85f, 0.70f, 0.45f, Color(0xFFA01EE6), 0.0015f, 0.0012f, 0.09f, 0.12f, 0.8f),
    Blob(0.15f, 0.80f, 0.40f, Color(0xFF6432FF), 0.0010f, 0.0008f, 0.11f, 0.09f, 2.0f),
)

private fun DrawScope.drawMesh(timeMs: Float) {
    drawRect(color = Color(0xFF12003A))
    val minDim = min(size.width, size.height)
    BLOBS.forEach { blob ->
        val cx = (blob.baseX + sin(timeMs * blob.speedX + blob.phase) * blob.offsetX) * size.width
        val cy = (blob.baseY + cos(timeMs * blob.speedY + blob.phase * 0.7f) * blob.offsetY) * size.height
        val radius = blob.radiusRatio * minDim
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    blob.color.copy(alpha = 0.75f),
                    blob.color.copy(alpha = 0.30f),
                    Color.Transparent
                ),
                center = Offset(cx, cy),
                radius = radius
            ),
            radius = radius,
            center = Offset(cx, cy),
            blendMode = BlendMode.Plus
        )
    }
    drawRect(
        brush = Brush.verticalGradient(
            listOf(Color(0x40140532), Color(0x55080220))
        )
    )
}

@Composable
fun MeshGradientScreen(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "mesh")
    val timeMs by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1_000_000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1_000_000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "time"
    )

    Box(modifier = modifier) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawMesh(timeMs)
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Hi, its time for a practice",
                color = Color.White.copy(alpha = 0.92f),
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.2.sp
            )
            Spacer(modifier = Modifier.height(32.dp))
            GlassButton(label = "Start Sessions", onClick = {})
        }
    }
}

@Composable
fun GlassButton(label: String, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50.dp),
        color = Color.White.copy(alpha = 0.15f),
        border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.35f)),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(50.dp),
                color = Color.Transparent,
                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.45f))
            ) {
                Box(modifier = Modifier.size(36.dp), contentAlignment = Alignment.Center) {
                    Canvas(modifier = Modifier.size(14.dp)) {
                        drawPath(
                            path = Path().apply {
                                moveTo(0f, 0f)
                                lineTo(size.width, size.height / 2f)
                                lineTo(0f, size.height)
                                close()
                            },
                            color = Color.White
                        )
                    }
                }
            }
            Text(
                text = label,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.3.sp
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun Preview() {
    MeshGradientTheme {
        MeshGradientScreen(modifier = Modifier.fillMaxSize())
    }
}
