package com.zihadrizkyef.novaprefimplementation

import com.zenwel.kpref.KPref

class AppPref : KPref() {
    var username by stringPref("Guest")
    var isDarkMode by booleanPref(false)
    var counter by intPref(0)
}