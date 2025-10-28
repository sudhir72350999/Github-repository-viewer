package com.example.githubrepositoriesviewer.ui

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.view.ViewCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.githubrepositoriesviewer.R
import com.example.githubrepositoriesviewer.data.model.Repo

class RepoAdapter(private val repo: List<Repo>) :
RecyclerView.Adapter<RepoAdapter.RepoViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RepoViewHolder {
       val view = LayoutInflater.from(parent.context).inflate(R.layout.item_repo,parent,false)
        return RepoViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: RepoViewHolder,
        position: Int
    ) {

        val repo = repo[position]
        holder.name.text = repo.name
        holder.description.text = repo.description
        holder.stars.text = "${repo.stargazers_count}"

        holder.itemView.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(repo.html_url))
            holder.itemView.context.startActivity(intent)
        }

    }

    override fun getItemCount(): Int {
       return  repo.size
    }

    inner class RepoViewHolder(itemview: View): RecyclerView.ViewHolder(itemview){
        val name : TextView = itemview.findViewById(R.id.name)
        val description : TextView = itemview.findViewById(R.id.description)
        val stars : TextView = itemview.findViewById(R.id.stars)

    }



}