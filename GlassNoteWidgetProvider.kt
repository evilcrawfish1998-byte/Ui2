package com.glassui.s24ultra.widgets

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.glassui.s24ultra.GlassPrefs
import com.glassui.s24ultra.MainActivity
import com.glassui.s24ultra.R

class GlassNoteWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val style = GlassPrefs.getStyle(context)
        val noteText = GlassPrefs.getNoteText(context)
        val openIntent = PendingIntent.getActivity(
            context, 1, Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_glass_note)
            views.setInt(R.id.widget_root, "setBackgroundResource", style.drawableRes)
            views.setTextViewText(R.id.note_body, noteText)
            views.setOnClickPendingIntent(R.id.widget_root, openIntent)
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
