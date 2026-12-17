package com.glassui.s24ultra

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import com.glassui.s24ultra.widgets.GlassBatteryWidgetProvider
import com.glassui.s24ultra.widgets.GlassCalendarWidgetProvider
import com.glassui.s24ultra.widgets.GlassClockWidgetProvider
import com.glassui.s24ultra.widgets.GlassNoteWidgetProvider

enum class GlassStyle(val key: String, val label: String, val drawableRes: Int) {
    ULTRA_CLEAR("clear", "Ultra Clear Glass", R.drawable.bg_glass_clear),
    FROSTED_LIGHT("frosted", "Frosted iOS Glass", R.drawable.bg_glass_frosted),
    SMOKED_DARK("smoked", "Smoked Dark Glass", R.drawable.bg_glass_smoked);

    companion object {
        fun fromKey(key: String?): GlassStyle =
            entries.firstOrNull { it.key == key } ?: ULTRA_CLEAR
    }
}

object GlassPrefs {
    private const val PREFS_NAME = "glass_ui_prefs"
    private const val KEY_STYLE = "glass_style"
    private const val KEY_NOTE = "glass_note_text"

    fun getStyle(context: Context): GlassStyle {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return GlassStyle.fromKey(prefs.getString(KEY_STYLE, GlassStyle.ULTRA_CLEAR.key))
    }

    fun setStyle(context: Context, style: GlassStyle) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_STYLE, style.key)
            .apply()
        refreshAllWidgets(context)
    }

    fun getNoteText(context: Context): String {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_NOTE, "Stay sharp. Smooth glass setup on S24 Ultra.") ?: ""
    }

    fun setNoteText(context: Context, text: String) {
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_NOTE, text)
            .apply()
        refreshAllWidgets(context)
    }

    fun refreshAllWidgets(context: Context) {
        val providers = listOf(
            GlassClockWidgetProvider::class.java,
            GlassBatteryWidgetProvider::class.java,
            GlassNoteWidgetProvider::class.java,
            GlassCalendarWidgetProvider::class.java
        )
        val manager = AppWidgetManager.getInstance(context)
        for (provider in providers) {
            val ids = manager.getAppWidgetIds(ComponentName(context, provider))
            if (ids.isNotEmpty()) {
                val intent = Intent(context, provider).apply {
                    action = AppWidgetManager.ACTION_APPWIDGET_UPDATE
                    putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, ids)
                }
                context.sendBroadcast(intent)
            }
        }
    }
}
