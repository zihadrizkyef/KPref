package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class IsolatedSharedPrefFileTest {

    private class MyPref(fileName: String) : KPref() {
        override var prefName = fileName

        var intVal by intPref(0)
        var floatVal by floatPref(0f)
        var boolVal by booleanPref(false)
        var longVal by longPref(0L)
    }

    private lateinit var prefA: MyPref
    private lateinit var prefB: MyPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        val fileA = "prefA_${System.nanoTime()}"
        val fileB = "prefB_${System.nanoTime()}"

        prefA = MyPref(fileA)
        prefB = MyPref(fileB)

        prefA.clear()
        prefB.clear()
    }

    @Test
    fun should_not_share_data_between_different_files() {
        prefA.intVal = 10
        prefB.intVal = 20

        assertEquals(10, prefA.intVal)
        assertEquals(20, prefB.intVal)
    }

    @Test
    fun should_isolate_all_types_between_files() {
        prefA.intVal = 1
        prefA.floatVal = 2f
        prefA.boolVal = true
        prefA.longVal = 3L

        // prefB harus tetap default
        assertEquals(0, prefB.intVal)
        assertEquals(0f, prefB.floatVal, 0.0001f)
        assertFalse(prefB.boolVal)
        assertEquals(0L, prefB.longVal)
    }

    @Test
    fun should_not_affect_other_file_when_overwriting() {
        prefA.intVal = 1
        prefB.intVal = 2

        prefA.intVal = 99

        assertEquals(99, prefA.intVal)
        assertEquals(2, prefB.intVal)
    }

    @Test
    fun should_clear_only_its_own_file() {
        prefA.intVal = 1
        prefB.intVal = 2

        prefA.clear()

        assertEquals(0, prefA.intVal)
        assertEquals(2, prefB.intVal) // tidak ikut ke-clear
    }

    @Test
    fun should_keep_defaults_isolated_between_files() {
        assertEquals(0, prefA.intVal)
        assertEquals(0, prefB.intVal)

        prefA.intVal = 100

        assertEquals(100, prefA.intVal)
        assertEquals(0, prefB.intVal)
    }

    @Test
    fun should_not_leak_data_between_files_even_after_multiple_operations() {
        prefA.intVal = 1
        prefA.floatVal = 2f
        prefA.boolVal = true
        prefA.longVal = 3L

        prefB.intVal = 10
        prefB.floatVal = 20f
        prefB.boolVal = false
        prefB.longVal = 30L

        assertEquals(1, prefA.intVal)
        assertEquals(2f, prefA.floatVal, 0.0001f)
        assertTrue(prefA.boolVal)
        assertEquals(3L, prefA.longVal)

        assertEquals(10, prefB.intVal)
        assertEquals(20f, prefB.floatVal, 0.0001f)
        assertFalse(prefB.boolVal)
        assertEquals(30L, prefB.longVal)
    }
}