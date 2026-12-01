package io.github.zhellplay.zboost.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_profiles")
data class GameProfileEntity(
    @PrimaryKey val packageName: String,
    val profileType: String = "balanced",
    val refreshRate: Int = 60,
    val lockBrightness: Boolean = false,
    val hideNotifications: Boolean = false,
    val freeRam: Boolean = true,
    val freezeApps: Boolean = false,
    val pauseGoogle: Boolean = false,
    val vpnPriority: Boolean = false,
    val disableScan: Boolean = false,
    val showHud: Boolean = true,
    val hudPosition: String = "top_right"
)
