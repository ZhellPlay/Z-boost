package io.github.zhellplay.zboost.core.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [SessionEntity::class, GameProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class ZBoostDatabase : RoomDatabase() {
    abstract fun sessionDao(): SessionDao
    abstract fun gameProfileDao(): GameProfileDao
}
