package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.zenwel.kpref.WriteMode


internal class FloatPreferences(
    private val defaultValue: Float,
    override val key: String? = null,
) : IPropertyPreferences<Float>() {
    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: Float,
        writeMode: WriteMode,
    ) {
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putFloat(
                key,
                value,
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): Float {
        return pref.getFloat(key, defaultValue)
    }
}