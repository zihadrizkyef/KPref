package com.zenwel.kpref

import android.content.Context
import androidx.core.content.edit
import com.google.gson.reflect.TypeToken
import com.zenwel.kpref.propertypref.BooleanPreferences
import com.zenwel.kpref.propertypref.FloatPreferences
import com.zenwel.kpref.propertypref.GsonNullablePreferences
import com.zenwel.kpref.propertypref.GsonPreferences
import com.zenwel.kpref.propertypref.IPropertyPreferences
import com.zenwel.kpref.propertypref.IntPreferences
import com.zenwel.kpref.propertypref.LongPreferences
import com.zenwel.kpref.propertypref.StringNullablePreferences
import com.zenwel.kpref.propertypref.StringPreferences


abstract class KPref {
    open var prefName = this::class.simpleName
        ?: throw IllegalStateException("Anonymous class is not supported, override `prefName` manually")
    open var prefMode = Context.MODE_PRIVATE
    open var writeMode = WriteMode.APPLY

    internal val sharedPreferences by lazy {
        KPrefConfig.getContext().getSharedPreferences(prefName, prefMode)
    }

    fun booleanPref(default: Boolean, key: String? = null): IPropertyPreferences<Boolean> =
        BooleanPreferences(defaultValue = default, key = key)

    fun floatPref(default: Float, key: String? = null): IPropertyPreferences<Float> =
        FloatPreferences(defaultValue = default, key = key)

    fun intPref(default: Int, key: String? = null): IPropertyPreferences<Int> =
        IntPreferences(defaultValue = default, key = key)

    fun longPref(default: Long, key: String? = null): IPropertyPreferences<Long> =
        LongPreferences(defaultValue = default, key = key)

    fun stringPref(default: String, key: String? = null): IPropertyPreferences<String> =
        StringPreferences(defaultValue = default, key = key)

    fun stringNullablePref(default: String, key: String? = null): IPropertyPreferences<String?> =
        StringNullablePreferences(key = key)

    inline fun <reified T : Any> gsonPref(
        default: T,
        key: String? = null,
    ): IPropertyPreferences<T> =
        GsonPreferences(defaultValue = default, type = object : TypeToken<T>() {}.type, key = key)

    inline fun <reified T : Any> gsonNullablePref(key: String? = null): IPropertyPreferences<T?> =
        GsonNullablePreferences(type = object : TypeToken<T>() {}.type, key = key)

    fun clear() = sharedPreferences.edit(commit = true) { clear() }
}