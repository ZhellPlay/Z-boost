package io.github.zhellplay.zboost.core.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface GameProfileDao {
    @Query("SELECT * FROM game_profiles WHERE packageName = :packageName")
    fun getProfile(packageName: String): Flow<GameProfileEntity?>

    @Query("SELECT * FROM game_profiles")
    fun getAll(): Flow<List<GameProfileEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(profile: GameProfileEntity)

    @Query("DELETE FROM game_profiles WHERE packageName = :packageName")
    suspend fun delete(packageName: String)
}
