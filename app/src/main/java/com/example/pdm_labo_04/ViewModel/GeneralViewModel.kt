package com.example.pdm_labo_04.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pdm_labo_04.Model.Post
import com.example.pdm_labo_04.PostApp
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class GeneralViewModel : ViewModel() {
    private val postDao = PostApp.database.postDao()

    val posts: StateFlow<List<Post>> = postDao.getAllPosts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addPost(title: String, content: String) {
        viewModelScope.launch {
            val newPost = Post(id = 0, title = title, content = content)
            postDao.insertPost(newPost)
        }
    }
}