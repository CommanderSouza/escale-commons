// SPDX-License-Identifier: GPL-3.0-or-later
package org.fossify.commons.escale

import android.content.res.ColorStateList
import android.graphics.drawable.GradientDrawable
import android.graphics.drawable.RippleDrawable
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import org.fossify.commons.R
import org.fossify.commons.views.MyTextView

/**
 * Lays an upstream settings screen out as Escale's own: each section's rows become one group of
 * cards (`medium` corners at the group's ends, `extraSmall` between rows, 2 dp apart, 12 dp from
 * the screen's edges) under a small title, with no divider lines. It only restyles the views the
 * layout already has, so upstream's settings layouts keep merging, and it can run again whenever
 * a row is shown or hidden.
 */
object EscaleSettings {
    /** `settings_holder` in every Fossify settings layout, and the screens built like one. */
    private val holders = setOf("settings_holder", "conversation_details_holder")

    fun isSettings(group: ViewGroup): Boolean =
        group is LinearLayout && group.id != View.NO_ID &&
            runCatching { group.resources.getResourceEntryName(group.id) }.getOrNull() in holders

    private fun shown(holder: LinearLayout) = (0 until holder.childCount).map { holder.getChildAt(it).visibility == View.VISIBLE }

    fun group(holder: LinearLayout) {
        // Rows that come or go later change which one is at the group's end.
        if (holder.getTag(R.id.escale_group) == null) {
            holder.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
                if (holder.getTag(R.id.escale_group) != shown(holder)) holder.post { group(holder) }
            }
        }
        val res = holder.resources
        fun dp(v: Int) = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v.toFloat(), res.displayMetrics).toInt()
        val outer = res.getDimension(R.dimen.escale_corner_medium)
        val inner = res.getDimension(R.dimen.escale_corner_extra_small)
        val card = holder.context.getColor(R.color.escale_surface_container)
        val ripple = ColorStateList.valueOf(holder.context.getColor(R.color.you_ripple_color))

        // Sections: a title, then rows, up to the next title or divider.
        val sections = mutableListOf<MutableList<View>>(mutableListOf())
        for (i in 0 until holder.childCount) {
            val child = holder.getChildAt(i)
            when {
                child is TextView && child !is MyTextView -> {
                    sections += mutableListOf<View>()
                    (child.layoutParams as? LinearLayout.LayoutParams)?.let { it.marginStart = dp(28); it.marginEnd = dp(28); child.layoutParams = it }
                    child.setPadding(0, dp(16), 0, dp(8))
                }
                child !is ViewGroup && child !is MyTextView -> {
                    child.visibility = View.GONE
                    sections += mutableListOf<View>()
                }
                else -> sections.last() += child
            }
        }
        for (rows in sections) {
            val shown = rows.filter { it.visibility == View.VISIBLE }
            shown.forEachIndexed { n, row ->
                val radii = FloatArray(8) { k -> if ((k < 4 && n == 0) || (k >= 4 && n == shown.lastIndex)) outer else inner }
                val shape = GradientDrawable().apply { setColor(card); cornerRadii = radii }
                val mask = GradientDrawable().apply { setColor(0xFFFFFFFF.toInt()); cornerRadii = radii }
                row.background = RippleDrawable(ripple, shape, mask)
                (row.layoutParams as? LinearLayout.LayoutParams)?.let {
                    it.marginStart = dp(12); it.marginEnd = dp(12)
                    it.topMargin = if (n == 0) 0 else dp(2)
                    row.layoutParams = it
                }
            }
        }
        holder.setPadding(holder.paddingLeft, holder.paddingTop, holder.paddingRight, dp(24))
        holder.setTag(R.id.escale_group, shown(holder))
    }
}
