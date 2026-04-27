package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import androidx.core.content.edit
import com.google.gson.Gson
import com.zenwel.kpref.KPrefConfig
import com.zenwel.kpref.WriteMode
import java.lang.reflect.Type


class GsonPreferences<T : Any>(
    private val defaultValue: T,
    private val type: Type,
    override val key: String? = null,
) : IPropertyPreferences<T>() {
    private val gson: Gson
        get() = KPrefConfig.gson

    override fun saveToPref(
        pref: SharedPreferences,
        key: String,
        value: T,
        writeMode: WriteMode,
    ) {
        val json = gson.toJson(value)
        pref.edit(commit = writeMode == WriteMode.COMMIT) {
            putString(
                key,
                json
            )
        }
    }

    override fun getFromPref(pref: SharedPreferences, key: String): T {
        val json = pref.getString(
            key,
            "",
        )

        return try {
            gson.fromJson(json, type)
        } catch (_: Exception) {
            defaultValue
        }
    }
}