package org.fossify.commons.activities

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import org.fossify.commons.escale.EscaleLook
import org.fossify.commons.extensions.baseConfig
import org.fossify.commons.helpers.MyContextWrapper
import org.fossify.commons.helpers.REQUEST_APP_UNLOCK
import org.fossify.commons.helpers.isTiramisuPlus

abstract class BaseComposeActivity : ComponentActivity() {
    private var useBinaryStorageUnits = false
    private var drawnWith: EscaleLook.Look? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        EscaleLook.apply(this)
        drawnWith = EscaleLook.look
        super.onCreate(savedInstanceState)
        useBinaryStorageUnits = baseConfig.useBinaryStorageUnits
    }

    override fun onResume() {
        super.onResume()
        if (useBinaryStorageUnits != baseConfig.useBinaryStorageUnits) {
            recreate()
            return
        }
        EscaleLook.refresh(this, drawnWith)
        maybeLaunchAppUnlockActivity(REQUEST_APP_UNLOCK)
    }

    override fun attachBaseContext(newBase: Context) {
        if (newBase.baseConfig.useEnglish && !isTiramisuPlus()) {
            super.attachBaseContext(MyContextWrapper(newBase).wrap(newBase, "en"))
        } else {
            super.attachBaseContext(newBase)
        }
    }
}
