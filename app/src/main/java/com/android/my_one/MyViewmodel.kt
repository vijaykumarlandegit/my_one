package com.android.my_one

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.android.my_one.data.ApiResponse
import com.android.my_one.data.ApiResponse2
import com.android.my_one.data.UserEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyViewmodel @Inject constructor(
  private val repo: MyRepository
) : ViewModel() {
    private var _data = MutableStateFlow<List<UserEntity>>(emptyList())
    var data : StateFlow<List<UserEntity>> = _data

    fun getData(){
        viewModelScope.launch{
            val res = repo.getData()
            res.collect {
                _data.emit(it)
            }
        }
    }
    init {//init runs immediately after the constructor is called.
        refreshData()
    }
    fun refreshData(){
        viewModelScope.launch{
            repo.refreshApi()
        }

    }
}
