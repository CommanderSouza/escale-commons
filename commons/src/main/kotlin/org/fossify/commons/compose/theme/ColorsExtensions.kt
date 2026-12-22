package org.fossify.commons.compose.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance

@get:ReadOnlyComposable
val disabledTextColor @Composable get() = SimpleTheme.colorScheme.onSurface.copy(alpha = 0.38f)

@get:ReadOnlyComposable
val textSubTitleColor @Composable get() = SimpleTheme.colorScheme.onSurfaceVariant

@get:ReadOnlyComposable
val iconsColor @Composable get() = SimpleTheme.colorScheme.onSurfaceVariant

@Composable
@ReadOnlyComposable
fun preferenceValueColor(isEnabled: Boolean) =
    if (isEnabled) SimpleTheme.colorScheme.onSurfaceVariant else disabledTextColor

@Composable
@ReadOnlyComposable
fun preferenceLabelColor(isEnabled: Boolean) = if (isEnabled) SimpleTheme.colorScheme.onSurface else disabledTextColor

fun Color.isLitWell(threshold: Float = LUMINANCE_THRESHOLD) = luminance() > threshold

fun Color.isNotLitWell(threshold: Float = LUMINANCE_THRESHOLD) = luminance() < threshold
