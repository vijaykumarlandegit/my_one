package com.android.my_one

import com.android.my_one.data.UserEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Test
import org.junit.runner.RunWith
import org.mockito.junit.MockitoJUnitRunner
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever
import com.google.common.truth.Truth.assertThat
import org.mockito.kotlin.verify


@RunWith(MockitoJUnitRunner::class)
class MyRepositoryTest {
    private val apiService: ApiService= mock()
    private val userDao: UserDoa = mock()
    private val myRepository :MyRepository = MyRepository(apiService,userDao)
    @Test
    fun getDataTest()= runTest{
        val data:List<UserEntity> = listOf(
            UserEntity(1,2,"M","M"),
            UserEntity(3,2,"M","D"),
        )
        whenever(userDao.getData()).thenReturn(flowOf( data))
        val result = myRepository.getData().first()

        assertThat(result).contains(UserEntity(1,2,"M","M"))
        verify(userDao).getData()

    }
}