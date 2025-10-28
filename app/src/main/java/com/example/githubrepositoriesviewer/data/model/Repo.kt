package com.example.githubrepositoriesviewer.data.model

data class Repo(
    val id:Int,
    val name:String,
    val full_name: String,
    val description:String?,
    val html_url: String,
    val stargazers_count:Int
)
