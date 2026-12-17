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
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class GlassCalendarWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        val style = GlassPrefs.getStyle(context)
        val now = Date()
        val weekday = SimpleDateFormat("EEEE", Locale.getDefault()).format(now).uppercase(Locale.getDefault())
        val day = SimpleDateFormat("d", Locale.getDefault()).format(now)
        val month = SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(now)

        val openIntent = PendingIntent.getActivity(
            context, 2, Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        for (appWidgetId in appWidgetIds) {
            val views = RemoteViews(context.packageName, R.layout.widget_glass_calendar)
            views.setInt(R.id.widget_root, "setBackgroundResource", style.drawableRes)
            views.setTextViewText(R.id.cal_weekday, weekday)
            views.setTextViewText(R.id.cal_day, day)
            views.setTextViewText(R.id.cal_month, month)
            views.setOnClickPendingIntent(R.id.widget_root, openIntent)
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}
