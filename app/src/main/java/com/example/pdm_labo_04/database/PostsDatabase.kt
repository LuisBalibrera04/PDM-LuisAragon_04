package com.example.pdm_labo_04.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pdm_labo_04.Model.Post

@Database(entities = [Post::class], version = 1, exportSchema = false)
abstract class PostsDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao
}