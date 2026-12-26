package com.ng7.widgets

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.Context
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * TextClock is used for the time itself: Android updates it from the system clock.
 * The date is refreshed whenever the provider receives an update.
 */
class ClockWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        val views = RemoteViews(context.packageName, R.layout.widget_clock)
        val date = SimpleDateFormat("EEEE, d MMMM", Locale.getDefault()).format(Date())
        views.setTextViewText(R.id.widget_date, date.uppercase(Locale.getDefault()))
        ids.forEach { manager.updateAppWidget(it, views) }
    }
}
