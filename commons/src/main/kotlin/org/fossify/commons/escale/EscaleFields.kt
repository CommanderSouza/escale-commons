// SPDX-License-Identifier: GPL-3.0-or-later
package org.fossify.commons.escale

import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.InsetDrawable
import android.graphics.drawable.StateListDrawable
import android.util.TypedValue
import android.view.View
import android.widget.EditText
import com.google.android.material.textfield.TextInputLayout
import org.fossify.commons.R

/**
 * Gives upstream's underlined text fields Material 3's outline with `extraSmall` corners, as in
 * Escale. Fields that draw their own background (search bars, the message field) stay as they are.
 */
object EscaleFields {
    fun style(field: EditText) {
        // The dialled number is large text over the keys, not a field.
        if (field.id != View.NO_ID && runCatching { field.resources.getResourceEntryName(field.id) }.getOrNull() == "dialpad_input") {
            field.background = null
            return
        }
        val ours = field.getTag(R.id.escale_field) == true
        if (!ours && field.background !is InsetDrawable) {
            // Upstream tints the underline with the accent; a filled field keeps its own colour.
            field.background?.clearColorFilter()
            return
        }
        if (generateSequence(field.parent) { it.parent }.any { it is TextInputLayout }) return
        fun dp(v: Int) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), field.resources.displayMetrics).toInt()
        fun outline(width: Int, color: Int) = GradientDrawable().apply {
            setStroke(dp(width), field.context.getColor(color))
            cornerRadius = field.resources.getDimension(R.dimen.escale_corner_extra_small)
        }
        field.background = StateListDrawable().apply {
            addState(intArrayOf(android.R.attr.state_focused), outline(2, R.color.escale_primary))
            addState(intArrayOf(), outline(1, R.color.escale_outline))
        }
        field.setPadding(dp(16), dp(12), dp(16), dp(12))
        field.minHeight = dp(48)
        field.setTag(R.id.escale_field, true)
    }
}
