package com.android.my_one

import com.android.my_one.data.ApiResponse
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("users")
    suspend fun getAllUsers(): Response<ApiResponse>

}