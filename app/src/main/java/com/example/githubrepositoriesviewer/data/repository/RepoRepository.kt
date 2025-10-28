package com.example.githubrepositoriesviewer.data.repository

import com.example.githubrepositoriesviewer.data.remote.RetrofitInstance

class RepoRepository {

    suspend fun getUserRepos(username: String)= RetrofitInstance.api.getUserRepos(username)
}