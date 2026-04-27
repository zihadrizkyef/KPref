package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.zenwel.kpref.WriteMode


internal class LongPreferences(
    private val defaultValue: Long,
    override val key: String? = null,
) : IPropertyPreferences<Long>() {
    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: Long,
        writeMode: WriteMode,
    ) {
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putLong(
                key,
                value,
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): Long {
        return pref.getLong(
            key,
            defaultValue,
        )
    }
}