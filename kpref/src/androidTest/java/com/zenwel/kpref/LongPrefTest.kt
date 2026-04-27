package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LongPrefTest {
    private class MyLongPref : KPref() {
        override var prefName = "test_${System.nanoTime()}"

        var score by longPref(999L)
    }

    private lateinit var pref: MyLongPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        pref = MyLongPref()
        pref.clear()
    }


    @Test
    fun should_return_default_value_when_empty() {
        assertEquals(999L, pref.score)
    }

    @Test
    fun should_persist_value_123() {
        pref.score = 123L
        assertEquals(123L, pref.score)
    }

    @Test
    fun should_persist_overwritten_value() {
        pref.score = 123L
        pref.score = 321L

        assertEquals(321L, pref.score)
    }

    @Test
    fun should_return_default_after_clear() {
        pref.score = 123L
        pref.clear()

        assertEquals(999L, pref.score)
    }

    @Test
    fun should_share_value_across_instances() {
        pref.score = 123L

        val newPref = MyLongPref()
        assertEquals(123L, newPref.score)
    }

    @Test
    fun should_persist_negative_value() {
        pref.score = -123L

        assertEquals(-123L, pref.score)
    }

    @Test
    fun should_reflect_changes_from_other_instance() {
        pref.score = 100L

        val other = MyLongPref()
        other.score = 200L

        assertEquals(200L, pref.score)
    }
}