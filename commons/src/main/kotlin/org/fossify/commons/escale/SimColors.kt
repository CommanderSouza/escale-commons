package org.fossify.commons.escale

import android.content.Context
import org.fossify.commons.R

/** Tells the SIM cards apart in the palette's colours, not the ones their settings give. */
fun Context.getSimColor(id: Int) = getColor(
    when (id) {
        1 -> R.color.escale_primary
        2 -> R.color.escale_tertiary
        else -> R.color.escale_secondary
    }
)
