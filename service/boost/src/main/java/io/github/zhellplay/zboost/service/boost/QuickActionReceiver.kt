package io.github.zhellplay.zboost.service.boost

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class QuickActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        when (intent.action) {
            BoostService.ACTION_STOP -> {
                context.stopService(Intent(context, BoostService::class.java))
            }
            BoostService.ACTION_TOGGLE_DND -> {
                Log.d("ZBoost", "Toggle DND")
            }
            BoostService.ACTION_TOGGLE_HUD -> {
                Log.d("ZBoost", "Toggle HUD")
            }
        }
    }
}
