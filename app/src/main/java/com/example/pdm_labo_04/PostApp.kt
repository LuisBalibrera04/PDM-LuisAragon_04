package com.example.pdm_labo_04

import android.app.Application
import androidx.room.Room
import com.example.pdm_labo_04.database.PostsDatabase

class PostApp : Application() {
    companion object {
        lateinit var database: PostsDatabase
    }

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            this,
            PostsDatabase::class.java,
            "posts_db"
        ).build()
    }
}