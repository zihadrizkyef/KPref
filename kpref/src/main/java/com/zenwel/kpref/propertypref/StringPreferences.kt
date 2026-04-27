package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.zenwel.kpref.WriteMode


internal class StringPreferences(
    private val defaultValue: String,
    override val key: String? = null,
) : IPropertyPreferences<String>() {
    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: String,
        writeMode: WriteMode,
    ) {
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putString(
                key,
                value,
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): String {
        return pref.getString(key, defaultValue)!!
    }


}