package com.android.my_one

import com.android.my_one.data.UserEntity

sealed class UiState {
    object Loading: UiState()
    data class Success(val data:List<UserEntity>) : UiState()
    data class Failure(val error:String) : UiState()
}