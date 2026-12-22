package org.fossify.commons

import android.app.Application
import android.content.res.Configuration
import androidx.lifecycle.ProcessLifecycleOwner
import org.fossify.commons.escale.EscaleLook
import org.fossify.commons.extensions.appLockManager
import org.fossify.commons.extensions.checkUseEnglish

open class FossifyApp : Application() {

    open val isAppLockFeatureAvailable = false

    override fun onCreate() {
        super.onCreate()
        EscaleLook.apply(this)
        checkUseEnglish()
        setupAppLockManager()
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        EscaleLook.apply(this)
    }

    private fun setupAppLockManager() {
        if (isAppLockFeatureAvailable) {
            ProcessLifecycleOwner.get().lifecycle.addObserver(appLockManager)
        }
    }
}
