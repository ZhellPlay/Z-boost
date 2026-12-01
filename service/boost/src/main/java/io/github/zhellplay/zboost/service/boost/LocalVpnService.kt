package io.github.zhellplay.zboost.service.boost

import android.net.VpnService
import android.content.Intent
import android.os.IBinder

class LocalVpnService : VpnService() {
    override fun onBind(intent: Intent?): IBinder? = super.onBind(intent)
}
