package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BooleanPrefTest {

    private class MyBooleanPref : KPref() {
        override var prefName = "test_${System.nanoTime()}"

        var isFollow by booleanPref(true)
        var isLogin by booleanPref(false)
    }

    private lateinit var pref: MyBooleanPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext

        KPrefConfig.init(context)

        pref = MyBooleanPref()
        pref.clear()
    }

    @Test
    fun should_return_default_value_when_empty() {
        assertTrue(pref.isFollow)
    }

    @Test
    fun should_persist_false_value() {
        pref.isFollow = false
        assertFalse(pref.isFollow)
    }

    @Test
    fun should_persist_overwritten_value() {
        pref.isFollow = true
        pref.isFollow = false

        assertFalse(pref.isFollow)
    }

    @Test
    fun should_return_default_after_clear() {
        pref.isFollow = false
        pref.clear()

        assertTrue(pref.isFollow)
    }

    @Test
    fun should_share_value_across_instances() {
        pref.isFollow = false

        val newPref = MyBooleanPref()
        assertFalse(newPref.isFollow)
    }

    @Test
    fun should_reflect_changes_from_other_instance() {
        pref.isFollow = true

        val other = MyBooleanPref()
        other.isFollow = false

        assertFalse(pref.isFollow)
    }

    @Test
    fun should_handle_same_value_write() {
        pref.isFollow = true
        pref.isFollow = true

        assertTrue(pref.isFollow)
    }

    @Test
    fun should_not_affect_other_keys() {
        pref.isFollow = false

        assertFalse(pref.isFollow)
        assertFalse(pref.isLogin) // default tetap
    }

    @Test
    fun default_value_should_not_be_persisted() {
        assertTrue(pref.isFollow)

        val newPref = MyBooleanPref()
        assertTrue(newPref.isFollow)
    }
}