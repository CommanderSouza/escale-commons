package org.fossify.commons.compose.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import org.fossify.commons.R
import org.fossify.commons.compose.extensions.MyDevices
import org.fossify.commons.compose.lists.SimpleColumnScaffold
import org.fossify.commons.compose.settings.SettingsListItem
import org.fossify.commons.compose.theme.AppThemeSurface
import org.fossify.commons.compose.theme.SimpleTheme

@Composable
internal fun AboutScreen(
    upstreamName: String,
    versionName: String,
    packageName: String,
    showFaq: Boolean,
    goBack: () -> Unit,
    onSourceClick: () -> Unit,
    onUpstreamClick: () -> Unit,
    onFaqClick: () -> Unit,
    onContributorsClick: () -> Unit,
    onLicenseClick: () -> Unit,
) {
    SimpleColumnScaffold(title = stringResource(R.string.about), goBack = goBack) {
        AboutItem(stringResource(R.string.source_code), R.drawable.ic_code_vector, onSourceClick)
        AboutItem(stringResource(R.string.based_on, upstreamName), R.drawable.ic_fork_vector, onUpstreamClick)
        if (showFaq) {
            AboutItem(stringResource(R.string.frequently_asked_questions), R.drawable.ic_help_outline_vector, onFaqClick)
        }
        AboutItem(stringResource(R.string.contributors), R.drawable.ic_groups_outline_vector, onContributorsClick)
        AboutItem(stringResource(R.string.third_party_licences), R.drawable.ic_article_outline_vector, onLicenseClick)
        SettingsListItem(
            tint = SimpleTheme.colorScheme.onSurfaceVariant,
            text = versionName,
            description = packageName,
            icon = R.drawable.ic_info_outline_vector,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun AboutItem(text: String, icon: Int, click: () -> Unit) {
    SettingsListItem(
        tint = SimpleTheme.colorScheme.onSurfaceVariant,
        click = click,
        text = text,
        icon = icon,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis
    )
}

@MyDevices
@Composable
private fun AboutScreenPreview() {
    AppThemeSurface {
        AboutScreen("Fossify Gallery", "Version: 0.1.0", "local.gallery.android", true, {}, {}, {}, {}, {}, {})
    }
}
