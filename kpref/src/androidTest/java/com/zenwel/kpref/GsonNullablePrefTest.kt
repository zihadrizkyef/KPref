package com.zenwel.kpref

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GsonNullablePrefTest {

    data class User(
        val name: String,
        val age: Int
    )

    private class MyPref(fileName: String) : KPref() {
        override var prefName = fileName

        var user by gsonNullablePref<User>()
    }

    private lateinit var pref: MyPref
    private lateinit var other: MyPref
    private lateinit var rawPrefs: android.content.SharedPreferences

    @Before
    fun setup() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        KPrefConfig.init(context)

        val fileName = "gson_nullable_${System.nanoTime()}"

        pref = MyPref(fileName)
        other = MyPref(fileName)

        rawPrefs = context.getSharedPreferences(fileName, 0)

        pref.clear()
    }

    @Test
    fun should_return_null_when_not_set() {
        assertNull(pref.user)
    }

    @Test
    fun should_persist_object() {
        pref.user = User("Zihad", 25)

        val result = pref.user!!
        assertEquals("Zihad", result.name)
        assertEquals(25, result.age)
    }

    @Test
    fun should_overwrite_existing_object() {
        pref.user = User("A", 1)
        pref.user = User("B", 2)

        val result = pref.user!!
        assertEquals("B", result.name)
        assertEquals(2, result.age)
    }

    @Test
    fun should_set_null_value() {
        pref.user = User("Temp", 1)
        pref.user = null

        assertNull(pref.user)
    }

    @Test
    fun should_share_across_instances() {
        pref.user = User("Shared", 99)

        val result = other.user!!
        assertEquals("Shared", result.name)
        assertEquals(99, result.age)
    }

    @Test
    fun should_reflect_changes_from_other_instance() {
        pref.user = User("A", 1)

        other.user = User("B", 2)

        val result = pref.user!!
        assertEquals("B", result.name)
        assertEquals(2, result.age)
    }

    @Test
    fun should_return_null_after_clear() {
        pref.user = User("Something", 10)

        pref.clear()

        assertNull(pref.user)
    }

    @Test
    fun should_return_null_when_json_corrupted() {
        rawPrefs.edit().putString("user", "{invalid_json").commit()

        assertNull(pref.user)
    }

    @Test
    fun should_not_leak_between_different_files() {
        val prefA = MyPref("A_${System.nanoTime()}")
        val prefB = MyPref("B_${System.nanoTime()}")

        prefA.clear()
        prefB.clear()

        prefA.user = User("A", 1)

        val resultA = prefA.user!!
        val resultB = prefB.user

        assertEquals("A", resultA.name)
        assertNull(resultB)
    }
}