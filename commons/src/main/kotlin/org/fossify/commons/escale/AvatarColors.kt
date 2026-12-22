package org.fossify.commons.escale

import android.content.Context
import androidx.annotation.ColorInt
import org.fossify.commons.R

/** The circle behind the letter that stands for a person or a group, and the letter on it. */
class AvatarColors(@param:ColorInt val background: Int, @param:ColorInt val content: Int)

private val PAIRS = listOf(
    R.color.escale_primary_container to R.color.escale_on_primary_container,
    R.color.escale_secondary_container to R.color.escale_on_secondary_container,
    R.color.escale_tertiary_container to R.color.escale_on_tertiary_container,
)

/** Always the same pair of the palette for the same [name]. */
fun Context.avatarColors(name: String): AvatarColors {
    val (background, content) = PAIRS[Math.floorMod(name.hashCode(), PAIRS.size)]
    return AvatarColors(getColor(background), getColor(content))
}
