package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.zenwel.kpref.WriteMode


internal class BooleanPreferences(
    private val defaultValue: Boolean,
    override val key: String? = null,
) : IPropertyPreferences<Boolean>() {
    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: Boolean,
        writeMode: WriteMode,
    ) {
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putBoolean(
                key,
                value,
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): Boolean {
        return pref.getBoolean(
            key,
            defaultValue,
        )
    }
}