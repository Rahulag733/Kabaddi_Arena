package com.example.kabaddiarena.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface MatchDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMatch(match: MatchEntity): Long

    @Query("SELECT * FROM matches ORDER BY matchDate DESC")
    fun getAllMatches(): Flow<List<MatchEntity>>

    @Query("SELECT * FROM matches WHERE id = :matchId")
    suspend fun getMatchById(matchId: Long): MatchEntity?

    @Query("UPDATE matches SET teamScore = :teamScore, playerPoints = :playerPoints WHERE id = :matchId")
    suspend fun updateMatchScore(matchId: Long, teamScore: Int, playerPoints: Int)

    @Insert
    suspend fun insertRaidEvent(event: RaidEventEntity)

    @Insert
    suspend fun insertTackleEvent(event: TackleEventEntity)

    @Insert
    suspend fun insertHeatmapCoordinate(coordinate: HeatmapCoordinateEntity)

    @Query("SELECT * FROM raid_events WHERE matchId = :matchId ORDER BY timestamp ASC")
    fun getRaidEventsForMatch(matchId: Long): Flow<List<RaidEventEntity>>

    @Query("SELECT * FROM tackle_events WHERE matchId = :matchId ORDER BY timestamp ASC")
    fun getTackleEventsForMatch(matchId: Long): Flow<List<TackleEventEntity>>

    @Query("SELECT * FROM heatmap_coordinates WHERE matchId = :matchId")
    fun getHeatmapCoordinatesForMatch(matchId: Long): Flow<List<HeatmapCoordinateEntity>>
}
