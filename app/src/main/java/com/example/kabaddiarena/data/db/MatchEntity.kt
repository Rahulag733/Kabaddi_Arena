package com.example.kabaddiarena.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "matches")
data class MatchEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val opponentTeamName: String,
    val matchDate: Long,
    val playerName: String,
    val matchType: String,
    val teamScore: Int = 0,
    val playerPoints: Int = 0,
    val isWin: Boolean = false
)
