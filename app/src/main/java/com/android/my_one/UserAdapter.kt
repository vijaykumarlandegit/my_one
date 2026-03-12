package com.android.my_one

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.android.my_one.UserAdapter.UserViewHolder
import com.android.my_one.data.ApiResponse
import com.android.my_one.data.ApiResponse2
import com.android.my_one.data.UserEntity
import com.android.my_one.databinding.UserSampleBinding

class UserAdapter : ListAdapter<UserEntity, UserAdapter.UserViewHolder>(DiffCallBack()) {
    class UserViewHolder(val binding: UserSampleBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UserViewHolder {
        val binding= UserSampleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return UserViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: UserViewHolder,
        position: Int
    ) {
        val data= getItem(position)
        Log.d("adapterCheck", "binding position = $position")
        holder.binding.mainText.text= "id = ${data.id}    age = ${data.age} \ncity = ${data.city} \ncompany state = ${data.state} \n"
    }

    class DiffCallBack : DiffUtil.ItemCallback<UserEntity>(){
        override fun areItemsTheSame(
            oldItem: UserEntity,
            newItem: UserEntity
        ): Boolean {
            return oldItem.id==newItem.id
        }

        override fun areContentsTheSame(
            oldItem: UserEntity,
            newItem: UserEntity
        ): Boolean {
            return oldItem==newItem
        }

    }




}