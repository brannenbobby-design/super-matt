package com.brannen.skynetwidget;

import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.Toast;

public final class MainActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        LinearLayout root = Screen.content(this);
        Screen.text(this, root, "SKYNET", 28, Screen.RED, true);
        Screen.text(this, root, "One row. Four shortcuts.", 16, Screen.WHITE, true);
        // The preview is a static illustration of the widget, not connected controls.
        android.view.View preview = getLayoutInflater().inflate(R.layout.skynet_widget, root, false);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, Screen.dp(this, 66));
        lp.bottomMargin = Screen.dp(this, 18);
        root.addView(preview, lp);
        Screen.button(this, root, "Add 4 × 1 widget", v -> pinWidget());
        Screen.button(this, root, "Open ChatGPT", v -> ChatGPT.open(this));
        Screen.text(this, root, "If the launcher does not show a confirmation, touch and hold "
            + "a blank spot on the home screen, choose Widgets, find Skynet Widget, and drag it into place.",
            14, Screen.MUTED, false);
        Screen.text(this, root, "Status and Tasks copy a request. Voice lets you review a dictated or typed draft. "
            + "All messages must be pasted and sent manually in your Dot conversation.", 15, Screen.WHITE, false);
        Switch link = new Switch(this);
        link.setText("Try opening the Dots link (experimental)");
        link.setTextColor(Screen.WHITE);
        link.setChecked(getSharedPreferences(ChatGPT.PREFS, MODE_PRIVATE).getBoolean(ChatGPT.TRY_DOTS, false));
        link.setOnCheckedChangeListener((button, checked) ->
            getSharedPreferences(ChatGPT.PREFS, Context.MODE_PRIVATE).edit()
                .putBoolean(ChatGPT.TRY_DOTS, checked).apply());
        root.addView(link, new LinearLayout.LayoutParams(-1,-2));
        Screen.text(this, root, "Off by default: opens the official app. The optional link may not route to "
            + "Skynet on your phone. This widget cannot read Dot status or send approvals.", 14, Screen.MUTED, false);
        Screen.text(this, root, "No account login, network permission, or Square access.", 13, Screen.MUTED, false);
    }
    private void pinWidget() {
        AppWidgetManager manager = AppWidgetManager.getInstance(this);
        if (manager.isRequestPinAppWidgetSupported()) {
            boolean requested = manager.requestPinAppWidget(
                new ComponentName(this, SkynetWidgetProvider.class), null, null);
            if (requested) {
                Toast.makeText(this, "Confirm on your home screen.", Toast.LENGTH_SHORT).show();
                return;
            }
        }
        Toast.makeText(this, "Add it manually from your home screen Widgets menu.", Toast.LENGTH_LONG).show();
    }
}
