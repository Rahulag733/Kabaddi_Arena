package com.example.kabaddiarena.data.repository

import com.example.kabaddiarena.data.db.HeatmapCoordinateEntity
import com.example.kabaddiarena.data.db.MatchDao
import com.example.kabaddiarena.data.db.MatchEntity
import com.example.kabaddiarena.data.db.RaidEventEntity
import com.example.kabaddiarena.data.db.TackleEventEntity
import kotlinx.coroutines.flow.Flow

class MatchRepository(private val matchDao: MatchDao) {
    val allMatches: Flow<List<MatchEntity>> = matchDao.getAllMatches()

    suspend fun insertMatch(match: MatchEntity): Long {
        return matchDao.insertMatch(match)
    }

    suspend fun getMatchById(matchId: Long): MatchEntity? {
        return matchDao.getMatchById(matchId)
    }

    suspend fun updateMatchScore(matchId: Long, teamScore: Int, playerPoints: Int) {
        matchDao.updateMatchScore(matchId, teamScore, playerPoints)
    }

    suspend fun insertRaidEvent(event: RaidEventEntity) {
        matchDao.insertRaidEvent(event)
    }

    suspend fun insertTackleEvent(event: TackleEventEntity) {
        matchDao.insertTackleEvent(event)
    }

    suspend fun insertHeatmapCoordinate(coordinate: HeatmapCoordinateEntity) {
        matchDao.insertHeatmapCoordinate(coordinate)
    }

    fun getRaidEventsForMatch(matchId: Long): Flow<List<RaidEventEntity>> {
        return matchDao.getRaidEventsForMatch(matchId)
    }

    fun getTackleEventsForMatch(matchId: Long): Flow<List<TackleEventEntity>> {
        return matchDao.getTackleEventsForMatch(matchId)
    }

    fun getHeatmapCoordinatesForMatch(matchId: Long): Flow<List<HeatmapCoordinateEntity>> {
        return matchDao.getHeatmapCoordinatesForMatch(matchId)
    }
}
