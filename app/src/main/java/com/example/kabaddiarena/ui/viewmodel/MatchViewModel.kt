package com.example.kabaddiarena.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kabaddiarena.data.db.HeatmapCoordinateEntity
import com.example.kabaddiarena.data.db.MatchEntity
import com.example.kabaddiarena.data.db.RaidEventEntity
import com.example.kabaddiarena.data.db.TackleEventEntity
import com.example.kabaddiarena.data.repository.MatchRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MatchViewModel(private val repository: MatchRepository) : ViewModel() {

    val allMatches = repository.allMatches

    private val _currentMatchId = MutableStateFlow<Long?>(null)
    val currentMatchId: StateFlow<Long?> = _currentMatchId.asStateFlow()

    fun startNewMatch(opponentName: String, date: Long, playerName: String, type: String) {
        viewModelScope.launch {
            val match = MatchEntity(
                opponentTeamName = opponentName,
                matchDate = date,
                playerName = playerName,
                matchType = type
            )
            val id = repository.insertMatch(match)
            _currentMatchId.value = id
        }
    }

    fun logRaidEvent(type: String) {
        val matchId = _currentMatchId.value ?: return
        viewModelScope.launch {
            val event = RaidEventEntity(matchId = matchId, type = type, timestamp = System.currentTimeMillis())
            repository.insertRaidEvent(event)
            updateScore(matchId, type, true)
        }
    }

    fun logTackleEvent(type: String) {
        val matchId = _currentMatchId.value ?: return
        viewModelScope.launch {
            val event = TackleEventEntity(matchId = matchId, type = type, timestamp = System.currentTimeMillis())
            repository.insertTackleEvent(event)
            updateScore(matchId, type, false)
        }
    }

    fun logHeatmapTap(x: Float, y: Float, isSuccess: Boolean) {
        val matchId = _currentMatchId.value ?: return
        viewModelScope.launch {
            val coordinate = HeatmapCoordinateEntity(matchId = matchId, x = x, y = y, isSuccess = isSuccess)
            repository.insertHeatmapCoordinate(coordinate)
        }
    }

    private suspend fun updateScore(matchId: Long, eventType: String, isRaid: Boolean) {
        val match = repository.getMatchById(matchId) ?: return
        var teamScore = match.teamScore
        var playerPoints = match.playerPoints

        when (eventType) {
            "Touch Point" -> { teamScore += 1; playerPoints += 1 }
            "Bonus Point" -> { teamScore += 1; playerPoints += 1 }
            "Super Raid" -> { teamScore += 3; playerPoints += 3 }
            "Successful Tackle" -> { teamScore += 1; playerPoints += 1 }
            "Super Tackle" -> { teamScore += 2; playerPoints += 2 }
            "All Out" -> { teamScore += 2 }
        }

        repository.updateMatchScore(matchId, teamScore, playerPoints)
    }
}

class MatchViewModelFactory(private val repository: MatchRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MatchViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MatchViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
