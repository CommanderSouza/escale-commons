package org.fossify.commons.compose.theme

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.fossify.commons.compose.extensions.TransparentSystemBars

@Composable
fun AppTheme(
    content: @Composable () -> Unit,
) {
    TransparentSystemBars()
    Theme(content)
}

@Composable
fun AppThemeSurface(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    AppTheme {
        Surface(modifier = modifier.fillMaxSize()) {
            content()
        }
    }
}
