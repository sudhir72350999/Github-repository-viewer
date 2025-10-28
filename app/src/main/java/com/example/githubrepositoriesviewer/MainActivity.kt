package com.example.githubrepositoriesviewer

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.githubrepositoriesviewer.ui.RepoAdapter
import com.example.githubrepositoriesviewer.viewmodel.RepoViewModel

class MainActivity : AppCompatActivity() {
    private var viewModel = RepoViewModel()
    private lateinit var recyclerView: RecyclerView
    private lateinit var userNameEditText: EditText
    private lateinit var searchBtn : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        viewModel = ViewModelProvider(this).get(RepoViewModel::class.java)

        recyclerView = findViewById(R.id.recyclerViewRepo)

        recyclerView.layoutManager = LinearLayoutManager(this)

        searchBtn = findViewById(R.id.searchbtn)
        userNameEditText = findViewById(R.id.usernameedittext)

        viewModel.repos.observe(this){
            repos -> recyclerView.adapter= RepoAdapter(repos)
        }

        viewModel.error.observe(this){
            error->
            Toast.makeText(this,error, Toast.LENGTH_LONG).show()
        }

        searchBtn.setOnClickListener {
            val username= userNameEditText.text.toString()
            if(username.isNotEmpty()){
                viewModel.fetchRepos(username)
            }
        }

    }
}