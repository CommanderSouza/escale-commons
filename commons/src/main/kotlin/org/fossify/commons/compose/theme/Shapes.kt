package org.fossify.commons.compose.theme

import androidx.annotation.DimenRes
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.dimensionResource
import org.fossify.commons.R

/** Material's shape scale with the launcher's roundness (see EscaleLook). */
@Composable
internal fun appShapes() = Shapes(
    extraSmall = corner(R.dimen.escale_corner_extra_small),
    small = corner(R.dimen.escale_corner_small),
    medium = corner(R.dimen.escale_corner_medium),
    large = corner(R.dimen.escale_corner_large),
    extraLarge = corner(R.dimen.escale_corner_extra_large),
)

@Composable
private fun corner(@DimenRes size: Int) = RoundedCornerShape(dimensionResource(size))
