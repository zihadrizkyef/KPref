package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IntPrefTest {
    private class MyIntPref : KPref() {
        override var prefName = "test_${System.nanoTime()}"

        var age by intPref(999)
    }

    private lateinit var pref: MyIntPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        pref = MyIntPref()
        pref.clear()
    }


    @Test
    fun should_return_default_value_when_empty() {
        assertEquals(999, pref.age)
    }

    @Test
    fun should_persist_value_123() {
        pref.age = 123
        assertEquals(123, pref.age)
    }

    @Test
    fun should_persist_overwritten_value() {
        pref.age = 123
        pref.age = 321

        assertEquals(321, pref.age)
    }

    @Test
    fun should_return_default_after_clear() {
        pref.age = 123
        pref.clear()

        assertEquals(999, pref.age)
    }

    @Test
    fun should_share_value_across_instances() {
        pref.age = 123

        val newPref = MyIntPref()
        assertEquals(123, newPref.age)
    }
}