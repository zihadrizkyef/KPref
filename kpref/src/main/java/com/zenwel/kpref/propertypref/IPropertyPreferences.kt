package com.zenwel.kpref.propertypref

import android.content.SharedPreferences
import com.zenwel.kpref.KPref
import com.zenwel.kpref.WriteMode
import kotlin.properties.ReadWriteProperty
import kotlin.reflect.KProperty

abstract class IPropertyPreferences<T> : ReadWriteProperty<KPref, T> {
    private lateinit var preferences: KPref
    private lateinit var property: KProperty<*>

    open val key: String? = null
    internal val preferenceKey: String
        get() = key ?: property.name

    operator fun provideDelegate(
        thisRef: KPref,
        property: KProperty<*>
    ): ReadWriteProperty<KPref, T> {
        this.preferences = thisRef
        this.property = property
        return this
    }

    override fun getValue(
        thisRef: KPref,
        property: KProperty<*>
    ): T {
        return getFromPref(preferences.sharedPreferences, preferenceKey)
    }

    override fun setValue(
        thisRef: KPref,
        property: KProperty<*>,
        value: T
    ) {
        saveToPref(preferences.sharedPreferences, preferenceKey, value, preferences.writeMode)
    }

    abstract fun saveToPref(pref: SharedPreferences, key: String, value: T, writeMode: WriteMode)
    abstract fun getFromPref(pref: SharedPreferences, key: String): T
}