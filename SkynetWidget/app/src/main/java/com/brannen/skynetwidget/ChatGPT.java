package com.brannen.skynetwidget;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

final class ChatGPT {
    static final String PACKAGE = "com.openai.chatgpt";
    static final String PREFS = "settings";
    static final String TRY_DOTS = "try_dots_link";

    // This is the official desktop Dots URL, not a documented mobile deep link.
    // Try the URL only in the installed ChatGPT app, never in mobile web.
    static boolean open(Activity activity) {
        if (activity.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean(TRY_DOTS, false)) {
            Intent dot = new Intent(Intent.ACTION_VIEW, Uri.parse("https://chatgpt.com/dots"));
            dot.addCategory(Intent.CATEGORY_BROWSABLE);
            dot.setPackage(PACKAGE);
            if (dot.resolveActivity(activity.getPackageManager()) != null && launch(activity, dot))
                return true;
        }
        Intent official = activity.getPackageManager().getLaunchIntentForPackage(PACKAGE);
        if (official != null && launch(activity, official)) return true;
        Toast.makeText(activity, "Install or update the official ChatGPT app first.", Toast.LENGTH_LONG).show();
        return false;
    }

    private static boolean launch(Activity activity, Intent intent) {
        try {
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(intent);
            return true;
        } catch (RuntimeException unavailable) {
            return false;
        }
    }

    static void copy(Activity activity, String message) {
        ClipboardManager clipboard = (ClipboardManager) activity.getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null) throw new IllegalStateException("Clipboard unavailable");
        clipboard.setPrimaryClip(ClipData.newPlainText("Skynet draft", message));
    }

    static boolean copyAndOpen(Activity activity, String message) {
        try {
            copy(activity, message);
        } catch (RuntimeException unavailable) {
            Toast.makeText(activity, "Clipboard unavailable. Try again.", Toast.LENGTH_LONG).show();
            return false;
        }
        Toast.makeText(activity, "Draft copied. Open Skynet, then paste and review.", Toast.LENGTH_LONG).show();
        return open(activity);
    }

    private ChatGPT() { }
}
