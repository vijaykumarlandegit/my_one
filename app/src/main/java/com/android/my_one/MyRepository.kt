package com.android.my_one

import android.util.Log
import androidx.room.Dao
import com.android.my_one.data.ApiResponse
import com.android.my_one.data.ApiResponse2
import com.android.my_one.data.UserEntity
import kotlinx.coroutines.flow.Flow
import java.security.cert.Extension
import javax.inject.Inject

class MyRepository @Inject constructor(
  private val apiService:ApiService,
  private val userDao: UserDoa
) {
     fun getData(): Flow<List<UserEntity>> = userDao.getData()
    suspend fun refreshApi() {

        try {
            val response= apiService.getAllUsers()
            if (response.isSuccessful) {
                val usersList = response.body()?.users ?: emptyList()
//                response.body()?.let {
//                    val usersList = it.users
//                }
//                if(response.body()!=null){
//                    val usersList = response.body()?.users
//                }
                Log.e("API", "HTTP success ${response.code()}")
                userDao.addData(usersList.toUserIntity())


            }
            else {
                Log.e("API", "HTTP Error ${response.code()}")
            }
        }catch (e: Exception){
            Log.e("API", e.message ?: "Error")
        }


    }

}

private fun List<ApiResponse2>.toUserIntity(): List<UserEntity> {
    return this.map {
        UserEntity(
            id = it.id,
            age=it.age,
            city = it.address.city,
            state = it.company.address.state
        )
    }
}
