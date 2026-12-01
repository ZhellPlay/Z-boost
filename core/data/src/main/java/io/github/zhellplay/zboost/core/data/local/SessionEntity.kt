package io.github.zhellplay.zboost.core.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val gamePackage: String,
    val gameName: String,
    val startTime: Long,
    val endTime: Long,
    val avgFps: Float,
    val avgTemp: Float,
    val peakTemp: Float,
    val avgPing: Int,
    val durationMs: Long
)
