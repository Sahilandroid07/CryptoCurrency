package com.cryptocurrency.common

import android.content.Context
import android.content.SharedPreferences
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PersistenceManager @Inject constructor(context: Context) {

    private var prefrences: SharedPreferences
    private var pContext: Context

    init {
        context?.let {
            pContext = it
            prefrences = it.getSharedPreferences(pContext.packageName, Context.MODE_PRIVATE)
        }
    }

    fun getPreferences(): SharedPreferences {
        return prefrences
    }

    private fun clearPrefrence(): String {
        try {
            getPreferences().edit().clear().apply()
            return "shared pref cleared"
        } catch (e: SecurityException) {
            return "SecurityException while clearing encrypted SharedPreferences - ${e.message}"
        } catch (e: Exception) {
            return "Exception while clearing encrypted SharedPreferences - ${e.message}"
        }
    }
}