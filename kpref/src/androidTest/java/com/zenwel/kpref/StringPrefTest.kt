package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class StringPrefTest {

    private class MyPref(fileName: String) : KPref() {
        override var prefName = fileName

        var name by stringPref("default_name")
        var note by stringPref("default_note")
    }

    private lateinit var pref: MyPref
    private lateinit var other: MyPref

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        val fileName = "string_pref_${System.nanoTime()}"

        pref = MyPref(fileName)
        other = MyPref(fileName)

        pref.clear()
    }

    @Test
    fun should_return_default_when_not_set() {
        assertEquals("default_name", pref.name)
    }

    @Test
    fun should_persist_value() {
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
    fun should_not_affect_other_keys() {
        pref.name = "Hello"
        pref.note = "World"

        assertEquals("Hello", pref.name)
        assertEquals("World", pref.note)
    }

    @Test
    fun should_return_default_after_clear() {
        pref.name = "Something"

        pref.clear()

        assertEquals("default_name", pref.name)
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
    fun should_handle_empty_string_as_valid_value() {
        pref.name = ""

        assertEquals("", pref.name)
    }

    @Test
    fun should_not_leak_between_different_files() {
        val prefA = MyPref("A_${System.nanoTime()}")
        val prefB = MyPref("B_${System.nanoTime()}")

        prefA.clear()
        prefB.clear()

        prefA.name = "A"

        assertEquals("A", prefA.name)
        assertEquals("default_name", prefB.name)
    }
}