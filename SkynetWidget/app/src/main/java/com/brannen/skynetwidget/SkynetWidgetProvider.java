package com.brannen.skynetwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;

public final class SkynetWidgetProvider extends AppWidgetProvider {
    @Override public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.skynet_widget);
            views.setOnClickPendingIntent(R.id.action_skynet, PendingIntent.getActivity(
                context, 100, new Intent(context, MainActivity.class),
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
            bind(context, views, R.id.action_status, WidgetActionActivity.STATUS, 101);
            bind(context, views, R.id.action_tasks, WidgetActionActivity.TASKS, 102);
            bind(context, views, R.id.action_voice, WidgetActionActivity.VOICE, 103);
            bind(context, views, R.id.action_chat, WidgetActionActivity.CHAT, 104);
            manager.updateAppWidget(id, views);
        }
    }
    private static void bind(Context context, RemoteViews views, int viewId, String action, int request) {
        Intent intent = new Intent(context, WidgetActionActivity.class);
        intent.setAction(action);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        views.setOnClickPendingIntent(viewId, PendingIntent.getActivity(
            context, request, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE));
    }
}
