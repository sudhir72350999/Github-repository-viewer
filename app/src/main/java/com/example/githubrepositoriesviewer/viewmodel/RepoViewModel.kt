package com.example.githubrepositoriesviewer.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.githubrepositoriesviewer.data.model.Repo
import com.example.githubrepositoriesviewer.data.repository.RepoRepository
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class RepoViewModel : ViewModel() {

    private val repository = RepoRepository()

    private val _repos = MutableLiveData<List<Repo>>()
    val repos: LiveData<List<Repo>> = _repos


    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error


    fun fetchRepos(username: String) {

        viewModelScope.launch {
            try {
                val repolist = repository.getUserRepos(username)
                _repos.value = repolist
            }
            catch (e: Exception){
                _error.value = e.message
            }
        }

    }
}