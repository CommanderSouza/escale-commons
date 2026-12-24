// SPDX-License-Identifier: GPL-3.0-or-later
package org.fossify.commons.escale

import android.content.res.ColorStateList
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.widget.TextView
import org.fossify.commons.R

/**
 * Upstream's empty states, an italic line and an underlined link, drawn as Escale's: a 64 dp
 * symbol over a plain bodyMedium line, and the link as a tonal button with `medium` corners.
 * It finds them by the ids every Fossify layout uses (`…_placeholder` and `…_placeholder_2`),
 * so the layouts stay upstream's.
 */
object EscaleEmpty {
    private fun name(view: View): String? =
        if (view.id == View.NO_ID) null else runCatching { view.resources.getResourceEntryName(view.id) }.getOrNull()

    fun isAction(view: View) = name(view)?.endsWith("_placeholder_2") == true

    fun style(view: TextView) {
        val name = name(view) ?: return
        when {
            name.endsWith("_placeholder_2") -> action(view)
            name.endsWith("_placeholder") -> line(view, name)
        }
    }

    private fun dp(view: View, v: Int) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), view.resources.displayMetrics).toInt()

    private fun line(view: TextView, name: String) {
        view.setTypeface(Typeface.DEFAULT, Typeface.NORMAL)
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
        view.alpha = 1f
        view.gravity = Gravity.CENTER
        val color = view.context.getColor(R.color.escale_on_surface_variant)
        view.setTextColor(color)
        val symbol = view.context.getDrawable(symbol(name))?.mutate() ?: return
        symbol.setTint(color)
        val size = dp(view, 64)
        symbol.setBounds(0, 0, size, size)
        view.setCompoundDrawables(null, symbol, null, null)
        view.compoundDrawablePadding = dp(view, 16)
        view.setPadding(dp(view, 16), dp(view, 48), dp(view, 16), dp(view, 16))
    }

    private fun action(view: TextView) {
        view.paintFlags = view.paintFlags and Paint.UNDERLINE_TEXT_FLAG.inv()
        view.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL))
        view.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14f)
        view.setTextColor(view.context.getColor(R.color.escale_on_secondary_container))
        view.minHeight = dp(view, 48)
        view.gravity = Gravity.CENTER
        view.setPadding(dp(view, 24), 0, dp(view, 24), 0)
        val radius = view.resources.getDimension(R.dimen.escale_corner_medium)
        val shape = GradientDrawable().apply { setColor(view.context.getColor(R.color.escale_secondary_container)); cornerRadius = radius }
        val mask = GradientDrawable().apply { setColor(0xFFFFFFFF.toInt()); cornerRadius = radius }
        view.background = RippleDrawable(ColorStateList.valueOf(view.context.getColor(R.color.you_ripple_color)), shape, mask)
    }

    /** A symbol for what the list holds, guessed from the id. */
    private fun symbol(name: String) = when {
        "search" in name -> R.drawable.sym_empty_search
        "keyword" in name || "block" in name -> R.drawable.sym_empty_block
        "conversation" in name -> R.drawable.sym_empty_chat
        "recent" in name || "call" in name -> R.drawable.sym_empty_history
        "media" in name || "director" in name -> R.drawable.sym_empty_image
        "folder" in name -> R.drawable.sym_empty_folder
        "contact" in name || "dialpad" in name || "fragment" in name || "group" in name -> R.drawable.sym_empty_person
        else -> R.drawable.sym_empty_inbox
    }
}
