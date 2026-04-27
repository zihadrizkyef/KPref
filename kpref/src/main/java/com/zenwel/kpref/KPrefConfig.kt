package com.zenwel.kpref

import android.content.Context
import com.google.gson.Gson

object KPrefConfig {
    private lateinit var appContext: Context
    internal lateinit var gson: Gson

    fun init(context: Context, gson: Gson = Gson()) {
        appContext = context.applicationContext
        this.gson = gson
    }

    internal fun getContext(): Context {
        if (::appContext.isInitialized) {
            return appContext
        } else {
            val className = this.javaClass.simpleName
            throw IllegalStateException("KPref is not initialized, call `$className.init(context)` first")
        }
    }
}