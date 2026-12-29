package com.brannen.skynetwidget;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

final class Screen {
    static final int RED = Color.rgb(255,82,82);
    static final int WHITE = Color.rgb(245,245,245);
    static final int MUTED = Color.rgb(190,190,190);

    static int dp(Activity a, int value) {
        return Math.round(value * a.getResources().getDisplayMetrics().density);
    }
    static LinearLayout content(Activity a) {
        ScrollView scroll = new ScrollView(a);
        scroll.setFillViewport(true);
        LinearLayout root = new LinearLayout(a);
        root.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(a, 20);
        root.setPadding(pad, pad, pad, pad);
        scroll.addView(root);
        // Explicit system-bar padding for target SDK 35+ edge-to-edge activities.
        if (Build.VERSION.SDK_INT >= 30) {
            scroll.setOnApplyWindowInsetsListener((view, insets) -> {
                android.graphics.Insets bars = insets.getInsets(WindowInsets.Type.systemBars()
                    | WindowInsets.Type.displayCutout());
                android.graphics.Insets ime = insets.getInsets(WindowInsets.Type.ime());
                view.setPadding(bars.left, bars.top, bars.right, Math.max(bars.bottom, ime.bottom));
                return insets;
            });
        }
        a.setContentView(scroll);
        return root;
    }
    static TextView text(Activity a, LinearLayout root, String s, int size, int color, boolean bold) {
        TextView label = new TextView(a);
        label.setText(s);
        label.setTextColor(color);
        label.setTextSize(size);
        if (bold) label.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2);
        lp.bottomMargin = dp(a, 12);
        root.addView(label, lp);
        return label;
    }
    static Button button(Activity a, LinearLayout root, String title, View.OnClickListener click) {
        Button button = new Button(a);
        button.setText(title);
        button.setAllCaps(false);
        button.setOnClickListener(click);
        button.setMinHeight(dp(a, 48));
        root.addView(button, new LinearLayout.LayoutParams(-1,-2));
        return button;
    }
    private Screen() {}
}
