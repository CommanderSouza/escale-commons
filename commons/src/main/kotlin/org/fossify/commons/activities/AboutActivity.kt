package org.fossify.commons.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.ui.res.stringResource
import org.fossify.commons.R
import org.fossify.commons.compose.extensions.enableEdgeToEdgeSimple
import org.fossify.commons.compose.screens.AboutScreen
import org.fossify.commons.compose.theme.AppThemeSurface
import org.fossify.commons.extensions.launchViewIntent
import org.fossify.commons.helpers.APP_FAQ
import org.fossify.commons.helpers.APP_ICON_IDS
import org.fossify.commons.helpers.APP_LAUNCHER_NAME
import org.fossify.commons.helpers.APP_LICENSES
import org.fossify.commons.helpers.APP_PACKAGE_NAME
import org.fossify.commons.helpers.APP_REPOSITORY_NAME
import org.fossify.commons.helpers.APP_VERSION_NAME
import org.fossify.commons.models.FAQItem

class AboutActivity : BaseComposeActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdgeSimple()
        // Upstream's repository name, "Gallery"; the forks add "-android".
        val repository = intent.getStringExtra(APP_REPOSITORY_NAME).orEmpty()
        val faqItems = intent.getSerializableExtra(APP_FAQ) as? ArrayList<FAQItem>
        setContent {
            AppThemeSurface {
                AboutScreen(
                    upstreamName = "Fossify $repository",
                    versionName = stringResource(R.string.version_placeholder, intent.getStringExtra(APP_VERSION_NAME).orEmpty()),
                    packageName = intent.getStringExtra(APP_PACKAGE_NAME).orEmpty(),
                    showFaq = !faqItems.isNullOrEmpty(),
                    goBack = ::finish,
                    onSourceClick = { launchViewIntent("https://git.disroot.org/souzaricardo/${repository.lowercase()}-android") },
                    onUpstreamClick = { launchViewIntent("https://github.com/FossifyOrg/$repository") },
                    onFaqClick = {
                        startActivity(page(FAQActivity::class.java).putExtra(APP_FAQ, faqItems))
                    },
                    onContributorsClick = { startActivity(Intent(this, ContributorsActivity::class.java)) },
                    onLicenseClick = {
                        startActivity(page(LicenseActivity::class.java).putExtra(APP_LICENSES, intent.getLongExtra(APP_LICENSES, 0)))
                    },
                )
            }
        }
    }

    private fun page(activity: Class<*>) = Intent(this, activity).apply {
        putExtra(APP_ICON_IDS, intent.getIntegerArrayListExtra(APP_ICON_IDS) ?: ArrayList<Int>())
        putExtra(APP_LAUNCHER_NAME, intent.getStringExtra(APP_LAUNCHER_NAME).orEmpty())
    }
}
