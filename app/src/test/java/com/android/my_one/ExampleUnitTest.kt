package com.android.my_one

import org.junit.Test

import org.junit.Assert.*
import com.google.common.truth.Truth.assertThat
/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }
    @Test
    fun test_asd() {
        val a = ASD()
       // assertEquals(4,a.asd(2,2))
        assertThat(a.asd(2,2)).isGreaterThan(3 )
    }
}