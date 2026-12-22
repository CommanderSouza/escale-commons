package org.fossify.commons.compose.theme

import android.content.Context
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.Typeface
import org.fossify.commons.R
import org.fossify.commons.compose.extensions.config
import org.fossify.commons.helpers.FONT_TYPE_CUSTOM
import org.fossify.commons.helpers.FONT_TYPE_MONOSPACE
import org.fossify.commons.helpers.FontHelper

@Composable
internal fun Theme(content: @Composable () -> Unit) {
    val view = LocalView.current
    val context = LocalContext.current
    val typography = if (view.isInEditMode) Typography() else getCustomTypography(context)

    MaterialTheme(
        colorScheme = appColorScheme(),
        typography = typography,
        shapes = appShapes(),
    ) {
        CompositionLocalProvider(
            LocalRippleConfiguration provides RippleConfiguration(color = SimpleTheme.colorScheme.onSurface),
            LocalDimensions provides CommonDimensions,
            content = content,
        )
    }
}

/** The launcher's palette, or the device's colours without it (see EscaleLook). */
@Composable
private fun appColorScheme() = (if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()).copy(
    primary = colorResource(R.color.escale_primary),
    onPrimary = colorResource(R.color.escale_on_primary),
    primaryContainer = colorResource(R.color.escale_primary_container),
    onPrimaryContainer = colorResource(R.color.escale_on_primary_container),
    secondary = colorResource(R.color.escale_secondary),
    onSecondary = colorResource(R.color.escale_on_secondary),
    secondaryContainer = colorResource(R.color.escale_secondary_container),
    onSecondaryContainer = colorResource(R.color.escale_on_secondary_container),
    tertiary = colorResource(R.color.escale_tertiary),
    onTertiary = colorResource(R.color.escale_on_tertiary),
    tertiaryContainer = colorResource(R.color.escale_tertiary_container),
    onTertiaryContainer = colorResource(R.color.escale_on_tertiary_container),
    error = colorResource(R.color.escale_error),
    onError = colorResource(R.color.escale_on_error),
    errorContainer = colorResource(R.color.escale_error_container),
    onErrorContainer = colorResource(R.color.escale_on_error_container),
    surface = colorResource(R.color.escale_surface),
    onSurface = colorResource(R.color.escale_on_surface),
    onSurfaceVariant = colorResource(R.color.escale_on_surface_variant),
    outline = colorResource(R.color.escale_outline),
    outlineVariant = colorResource(R.color.escale_outline_variant),
    inverseSurface = colorResource(R.color.escale_inverse_surface),
    inverseOnSurface = colorResource(R.color.escale_inverse_on_surface),
    inversePrimary = colorResource(R.color.escale_inverse_primary),
    surfaceDim = colorResource(R.color.escale_surface_dim),
    surfaceBright = colorResource(R.color.escale_surface_bright),
    surfaceContainerLowest = colorResource(R.color.escale_surface_container_lowest),
    surfaceContainerLow = colorResource(R.color.escale_surface_container_low),
    surfaceContainer = colorResource(R.color.escale_surface_container),
    surfaceContainerHigh = colorResource(R.color.escale_surface_container_high),
    surfaceContainerHighest = colorResource(R.color.escale_surface_container_highest),
    surfaceVariant = colorResource(R.color.escale_surface_variant),
    background = colorResource(R.color.escale_background),
    onBackground = colorResource(R.color.escale_on_background),
)

@Composable
private fun getCustomTypography(context: Context): Typography {
    val baseConfig = context.config
    val fontType = baseConfig.fontType
    
    val fontFamily = when (fontType) {
        FONT_TYPE_MONOSPACE -> FontFamily.Monospace
        FONT_TYPE_CUSTOM -> {
            val typeface = FontHelper.getTypeface(context)
            FontFamily(Typeface(typeface))
        }
        else -> FontFamily.Default
    }
    
    val defaultTypography = Typography()
    return Typography(
        displayLarge = defaultTypography.displayLarge.copy(fontFamily = fontFamily),
        displayMedium = defaultTypography.displayMedium.copy(fontFamily = fontFamily),
        displaySmall = defaultTypography.displaySmall.copy(fontFamily = fontFamily),
        headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = fontFamily),
        headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = fontFamily),
        headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = fontFamily),
        titleLarge = defaultTypography.titleLarge.copy(fontFamily = fontFamily),
        titleMedium = defaultTypography.titleMedium.copy(fontFamily = fontFamily),
        titleSmall = defaultTypography.titleSmall.copy(fontFamily = fontFamily),
        bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = fontFamily),
        bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = fontFamily),
        bodySmall = defaultTypography.bodySmall.copy(fontFamily = fontFamily),
        labelLarge = defaultTypography.labelLarge.copy(fontFamily = fontFamily),
        labelMedium = defaultTypography.labelMedium.copy(fontFamily = fontFamily),
        labelSmall = defaultTypography.labelSmall.copy(fontFamily = fontFamily),
    )
}
