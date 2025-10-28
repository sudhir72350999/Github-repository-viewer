package com.example.githubrepositoriesviewer.data.remote

import com.example.githubrepositoriesviewer.data.model.Repo
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("users/{username}/repos")
    suspend fun getUserRepos(
        @Path("username")username: String
    ): List<Repo>
}