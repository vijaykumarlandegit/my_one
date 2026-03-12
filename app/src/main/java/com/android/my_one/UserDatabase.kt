package com.android.my_one

import androidx.room.Database
import androidx.room.RoomDatabase
import com.android.my_one.data.UserEntity

@Database(entities = [UserEntity::class], version = 1)
abstract class UserDatabase(): RoomDatabase() {
    abstract fun userDao():UserDoa
}