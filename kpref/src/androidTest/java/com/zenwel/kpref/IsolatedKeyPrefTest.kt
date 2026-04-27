package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IsolatedKeyPrefTest {

    private class MyPref(suffix: String) : KPref() {
        override var prefName = "shared_test_pref" // SAME FILE

        var intVal by intPref(0, key = "int_$suffix")
        var floatVal by floatPref(0f, key = "float_$suffix")
        var boolVal by booleanPref(false, key = "bool_$suffix")
        var longVal by longPref(0L, key = "long_$suffix")
    }

    private lateinit var prefA: MyPref
    private lateinit var prefB: MyPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        val suffixA = "A_${System.nanoTime()}"
        val suffixB = "B_${System.nanoTime()}"

        prefA = MyPref(suffixA)
        prefB = MyPref(suffixB)

        // karena clear() global → cukup clear sekali
        prefA.clear()
    }

    @Test
    fun should_not_collide_between_different_keys() {
        prefA.intVal = 10
        prefB.intVal = 20

        assertEquals(10, prefA.intVal)
        assertEquals(20, prefB.intVal)
    }

    @Test
    fun should_isolate_all_types_by_key() {
        prefA.intVal = 1
        prefA.floatVal = 2f
        prefA.boolVal = true
        prefA.longVal = 3L

        // prefB tetap default
        assertEquals(0, prefB.intVal)
        assertEquals(0f, prefB.floatVal, 0.0001f)
        assertFalse(prefB.boolVal)
        assertEquals(0L, prefB.longVal)
    }

    @Test
    fun should_not_override_other_keys_when_one_changes() {
        prefA.intVal = 1
        prefA.floatVal = 2f

        prefA.intVal = 99

        assertEquals(99, prefA.intVal)
        assertEquals(2f, prefA.floatVal, 0.0001f)
    }

    @Test
    fun should_not_leak_values_between_instances() {
        prefA.intVal = 100

        assertEquals(100, prefA.intVal)
        assertEquals(0, prefB.intVal)
    }

    @Test
    fun should_clear_all_keys_in_same_file() {
        prefA.intVal = 1
        prefB.intVal = 2

        prefA.clear()

        // karena clear() global → semua ke-reset
        assertEquals(0, prefA.intVal)
        assertEquals(0, prefB.intVal)
    }

    @Test
    fun should_keep_multiple_keys_independent_within_same_instance() {
        prefA.intVal = 1
        prefA.floatVal = 2f
        prefA.boolVal = true
        prefA.longVal = 3L

        assertEquals(1, prefA.intVal)
        assertEquals(2f, prefA.floatVal, 0.0001f)
        assertTrue(prefA.boolVal)
        assertEquals(3L, prefA.longVal)
    }
}