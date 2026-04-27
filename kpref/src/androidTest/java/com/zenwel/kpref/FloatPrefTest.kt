package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FloatPrefTest {
    private class MyFloatPref : KPref() {
        override var prefName = "test_${System.nanoTime()}"

        var score by floatPref(999.34F)
    }

    private lateinit var pref: MyFloatPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        pref = MyFloatPref()
        pref.clear()
    }


    @Test
    fun should_return_default_value_when_empty() {
        assertEquals(999.34F, pref.score, 0.0001F)
    }

    @Test
    fun should_persist_value_123() {
        pref.score = 123F
        assertEquals(123F, pref.score, 0.0001F)
    }

    @Test
    fun should_persist_overwritten_value() {
        pref.score = 123F
        pref.score = 321F

        assertEquals(321F, pref.score, 0.0001F)
    }

    @Test
    fun should_return_default_after_clear() {
        pref.score = 123F
        pref.clear()

        assertEquals(999.34F, pref.score, 0.0001F)
    }

    @Test
    fun should_share_value_across_instances() {
        pref.score = 123F

        val newPref = MyFloatPref()
        assertEquals(123F, newPref.score, 0.0001F)
    }

    @Test
    fun should_handle_nan() {
        pref.score = Float.NaN

        assertTrue(pref.score.isNaN())
    }

    @Test
    fun should_handle_infinity() {
        pref.score = Float.POSITIVE_INFINITY

        assertEquals(Float.POSITIVE_INFINITY, pref.score, 0f)
    }

    @Test
    fun should_persist_negative_value() {
        pref.score = -123.45F

        assertEquals(-123.45F, pref.score, 0.0001F)
    }

    @Test
    fun should_reflect_changes_from_other_instance() {
        pref.score = 100F

        val other = MyFloatPref()
        other.score = 200F

        assertEquals(200F, pref.score, 0.0001F)
    }
}