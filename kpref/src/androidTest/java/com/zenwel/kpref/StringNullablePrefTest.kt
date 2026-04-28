package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class StringNullablePrefTest {

    private class MyPref(fileName: String) : KPref() {
        override var prefName = fileName

        var name by stringNullablePref()
        var note by stringNullablePref()
    }

    private lateinit var pref: MyPref
    private lateinit var other: MyPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        val fileName = "string_nullable_${System.nanoTime()}"

        pref = MyPref(fileName)
        other = MyPref(fileName)

        pref.clear()
    }

    @Test
    fun should_return_null_when_not_set() {
        assertNull(pref.name)
    }

    @Test
    fun should_persist_non_null_value() {
        pref.name = "Zihad"

        assertEquals("Zihad", pref.name)
    }

    @Test
    fun should_overwrite_existing_value() {
        pref.name = "A"
        pref.name = "B"

        assertEquals("B", pref.name)
    }

    @Test
    fun should_set_value_to_null() {
        pref.name = "Hello"
        pref.name = null

        assertNull(pref.name)
    }

    @Test
    fun should_not_affect_other_keys_when_set_null() {
        pref.name = "Hello"
        pref.note = "World"

        pref.name = null

        assertNull(pref.name)
        assertEquals("World", pref.note)
    }

    @Test
    fun should_share_value_across_instances() {
        pref.name = "Shared"

        assertEquals("Shared", other.name)
    }

    @Test
    fun should_reflect_changes_from_other_instance() {
        pref.name = "A"

        other.name = "B"

        assertEquals("B", pref.name)
    }

    @Test
    fun should_handle_empty_string_differently_from_null() {
        pref.name = ""

        assertEquals("", pref.name)

        pref.name = null

        assertNull(pref.name)
    }

    @Test
    fun should_return_null_after_clear() {
        pref.name = "Hello"

        pref.clear()

        assertNull(pref.name)
    }

    @Test
    fun should_not_leak_between_different_files() {
        val prefA = MyPref("A_${System.nanoTime()}")
        val prefB = MyPref("B_${System.nanoTime()}")

        prefA.clear()
        prefB.clear()

        prefA.name = "A"

        assertEquals("A", prefA.name)
        assertNull(prefB.name)
    }
}