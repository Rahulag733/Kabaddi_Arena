package com.example.kabaddiarena

import android.app.Application
import com.example.kabaddiarena.data.db.AppDatabase
import com.example.kabaddiarena.data.repository.MatchRepository

class KabaddiArenaApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { MatchRepository(database.matchDao()) }
}
