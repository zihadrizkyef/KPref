package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.zenwel.kpref.WriteMode


internal class IntPreferences(
    private val defaultValue: Int,
    override val key: String? = null,
) : IPropertyPreferences<Int>() {
    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: Int,
        writeMode: WriteMode,
    ) {
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putInt(
                key,
                value,
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): Int {
        return pref.getInt(key, defaultValue)
    }
}