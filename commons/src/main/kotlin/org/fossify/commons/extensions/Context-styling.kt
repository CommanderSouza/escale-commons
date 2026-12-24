package org.fossify.commons.extensions

import android.content.Context
import android.content.res.Configuration
import android.view.ViewGroup
import org.fossify.commons.R
import org.fossify.commons.escale.EscaleEmpty
import org.fossify.commons.escale.EscaleFields
import org.fossify.commons.escale.EscaleSettings
import org.fossify.commons.views.MyAppCompatCheckbox
import org.fossify.commons.views.MyAppCompatSpinner
import org.fossify.commons.views.MyAutoCompleteTextView
import org.fossify.commons.views.MyButton
import org.fossify.commons.views.MyCompatRadioButton
import org.fossify.commons.views.MyEditText
import org.fossify.commons.views.MyFloatingActionButton
import org.fossify.commons.views.MyMaterialSwitch
import org.fossify.commons.views.MySeekBar
import org.fossify.commons.views.MyTextInputLayout
import org.fossify.commons.views.MyTextView

fun Context.isSystemInDarkMode() = resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_YES != 0

fun Context.getProperTextColor() = getColor(R.color.you_neutral_text_color)

fun Context.getProperBackgroundColor() = getColor(R.color.you_background_color)

fun Context.getProperPrimaryColor() = getColor(R.color.you_primary_color)

fun Context.getProperStatusBarColor() = getColor(R.color.you_status_bar_color)

// get the color of the status bar with material activity, if the layout is scrolled down a bit
fun Context.getColoredMaterialStatusBarColor() = getColor(R.color.you_status_bar_color)

fun Context.updateTextColors(viewGroup: ViewGroup) {
    // Escale: every settings screen gets the launcher's grouped rows.
    if (EscaleSettings.isSettings(viewGroup)) EscaleSettings.group(viewGroup as android.widget.LinearLayout)
    val textColor = getProperTextColor()
    val backgroundColor = getProperBackgroundColor()
    val accentColor = getProperPrimaryColor()

    val cnt = viewGroup.childCount
    (0 until cnt).map { viewGroup.getChildAt(it) }.forEach {
        when (it) {
            is MyTextView -> { it.setColors(textColor, accentColor, backgroundColor); EscaleEmpty.style(it) }
            is MyAppCompatSpinner -> it.setColors(textColor, accentColor, backgroundColor)
            is MyCompatRadioButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MyAppCompatCheckbox -> it.setColors(textColor, accentColor, backgroundColor)
            is MyMaterialSwitch -> it.setColors(textColor, accentColor, backgroundColor)
            is MyEditText -> { it.setColors(textColor, accentColor, backgroundColor); EscaleFields.style(it) }
            is MyAutoCompleteTextView -> { it.setColors(textColor, accentColor, backgroundColor); EscaleFields.style(it) }
            is MyFloatingActionButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MySeekBar -> it.setColors(textColor, accentColor, backgroundColor)
            is MyButton -> it.setColors(textColor, accentColor, backgroundColor)
            is MyTextInputLayout -> it.setColors(textColor, accentColor, backgroundColor)
            is ViewGroup -> updateTextColors(it)
        }
    }
}

fun Context.getTimePickerDialogTheme() =
    if (isSystemInDarkMode()) R.style.MyTimePickerMaterialTheme_Dark else R.style.MyDateTimePickerMaterialTheme

fun Context.getDatePickerDialogTheme() = R.style.MyDateTimePickerMaterialTheme

fun Context.getPopupMenuTheme() =
    if (isSystemInDarkMode()) R.style.AppTheme_YouPopupMenuStyle else R.style.AppTheme_YouPopupMenuStyle_Light

fun Context.getBottomNavigationBackgroundColor() = getColor(R.color.you_bottom_bar_color)

fun Context.getDialogBackgroundColor() = getColor(R.color.you_dialog_background_color)
