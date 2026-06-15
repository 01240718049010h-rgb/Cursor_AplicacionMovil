package com.example.focusflowproductivitybycareer.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.focusflowproductivitybycareer.ui.theme.BorderDark
import com.example.focusflowproductivitybycareer.ui.theme.GradientCardEnd
import com.example.focusflowproductivitybycareer.ui.theme.GradientCardStart

@Composable
fun GradientCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 16.dp,
    gradientStart: Color = GradientCardStart,
    gradientEnd: Color = GradientCardEnd,
    borderColor: Color = BorderDark,
    contentPadding: Dp = 16.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(cornerRadius)
    Column(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(gradientStart, gradientEnd)
                )
            )
            .border(1.dp, borderColor, shape)
            .padding(contentPadding),
        content = content
    )
}
