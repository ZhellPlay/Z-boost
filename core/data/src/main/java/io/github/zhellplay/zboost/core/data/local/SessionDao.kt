package io.github.zhellplay.zboost.core.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {
    @Query("SELECT * FROM sessions ORDER BY startTime DESC LIMIT 20")
    fun getRecentSessions(): Flow<List<SessionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: SessionEntity)

    @Query("SELECT COUNT(*) FROM sessions")
    suspend fun getCount(): Int

    @Query("DELETE FROM sessions")
    suspend fun clearAll()
}
