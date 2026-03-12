package com.android.my_one.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey
    val id:Int,
    val age: Int,
    val city:String,
    val state: String
)
