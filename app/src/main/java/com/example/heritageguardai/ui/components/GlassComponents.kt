package com.example.heritageguardai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeChild

/**
 * Reusable GlassCard adhering to the Sandstone, Cream and Gold theme with Haze blur effect
 * and a translucent fallback where blur or hazeState is not provided.
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    shape: Shape = RoundedCornerShape(20.dp),
    containerColor: Color = Color.Unspecified,
    borderColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.35f),
    borderWidth: Dp = 1.dp,
    elevation: Dp = 4.dp,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.red < 0.2f
    val fallbackBg = if (isDark) Color(0xFF211C16).copy(alpha = 0.85f) else Color(0xFFFBF8F2).copy(alpha = 0.85f)
    val appliedBg = if (containerColor != Color.Unspecified) containerColor else fallbackBg

    val baseModifier = modifier
        .shadow(elevation, shape, clip = false)
        .clip(shape)
        .then(
            if (hazeState != null) {
                Modifier.hazeChild(state = hazeState)
            } else {
                Modifier.background(appliedBg)
            }
        )
        .border(BorderStroke(borderWidth, borderColor), shape)

    val finalModifier = if (onClick != null) {
        baseModifier.clickable(onClick = onClick)
    } else {
        baseModifier
    }

    Surface(
        modifier = finalModifier,
        color = Color.Transparent,
        shape = shape
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            content = content
        )
    }
}

/**
 * Reusable GlassTopBar with translucent glass background and Haze support.
 */
@Composable
fun GlassTopBar(
    title: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    navigationIcon: @Composable () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    val isDark = MaterialTheme.colorScheme.background.red < 0.2f
    val fallbackBg = if (isDark) Color(0xFF16130F).copy(alpha = 0.8f) else Color(0xFFFAF7F0).copy(alpha = 0.8f)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (hazeState != null) {
                    Modifier.hazeChild(state = hazeState)
                } else {
                    Modifier.background(fallbackBg)
                }
            )
            .border(
                BorderStroke(
                    0.5.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                ),
                RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
            ),
        color = Color.Transparent,
        shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                navigationIcon()
                Spacer(modifier = Modifier.width(8.dp))
                title()
            }
            Row(verticalAlignment = Alignment.CenterVertically, content = actions)
        }
    }
}

/**
 * Reusable GlassBottomBar with translucent glass background and Haze support.
 */
@Composable
fun GlassBottomBar(
    modifier: Modifier = Modifier,
    hazeState: HazeState? = null,
    content: @Composable RowScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.red < 0.2f
    val fallbackBg = if (isDark) Color(0xFF16130F).copy(alpha = 0.85f) else Color(0xFFFAF7F0).copy(alpha = 0.85f)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(
                if (hazeState != null) {
                    Modifier.hazeChild(state = hazeState)
                } else {
                    Modifier.background(fallbackBg)
                }
            )
            .border(
                BorderStroke(
                    0.5.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                ),
                RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
            ),
        color = Color.Transparent,
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
            content = content
        )
    }
}

/**
 * Reusable GlassButton with sand/gold gradient and glass styling.
 */
@Composable
fun GlassButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    containerColor: Color = MaterialTheme.colorScheme.primary,
    contentColor: Color = MaterialTheme.colorScheme.onPrimary,
    shape: Shape = RoundedCornerShape(16.dp),
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .shadow(6.dp, shape, clip = false),
        enabled = enabled,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
            disabledContainerColor = containerColor.copy(alpha = 0.4f),
            disabledContentColor = contentColor.copy(alpha = 0.6f)
        ),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
        content = content
    )
}

/**
 * Reusable GlassBottomSheet with blur/translucent glass styling.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlassBottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    sheetState: SheetState = rememberModalBottomSheetState(),
    hazeState: HazeState? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.red < 0.2f
    val fallbackBg = if (isDark) Color(0xFF211C16).copy(alpha = 0.92f) else Color(0xFFFAF7F0).copy(alpha = 0.92f)

    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = modifier,
        sheetState = sheetState,
        containerColor = Color.Transparent,
        scrimColor = Color.Black.copy(alpha = 0.5f),
        dragHandle = {
            Surface(
                modifier = Modifier.padding(vertical = 10.dp),
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                shape = RoundedCornerShape(2.dp)
            ) {
                Box(modifier = Modifier.size(width = 36.dp, height = 4.dp))
            }
        }
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (hazeState != null) {
                        Modifier.hazeChild(state = hazeState)
                    } else {
                        Modifier.background(fallbackBg)
                    }
                )
                .border(
                    BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
                    RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
                ),
            color = Color.Transparent,
            shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                content = content
            )
        }
    }
}
