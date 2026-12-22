package org.fossify.commons.extensions

import android.app.Activity
import org.fossify.commons.R

fun Activity.getThemeId() = if (isSystemInDarkMode()) R.style.AppTheme_Base_System else R.style.AppTheme_Base_System_Light
