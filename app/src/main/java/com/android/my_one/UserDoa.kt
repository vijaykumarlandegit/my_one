package com.android.my_one

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.android.my_one.data.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDoa {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend  fun addData(users : List<UserEntity>)

    @Query("SELECT * FROM users")
     fun getData(): Flow<List<UserEntity>>

}