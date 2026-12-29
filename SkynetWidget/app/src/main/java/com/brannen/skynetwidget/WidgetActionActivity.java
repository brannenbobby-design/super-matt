package com.brannen.skynetwidget;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;
import java.util.ArrayList;

public final class WidgetActionActivity extends Activity {
    static final String STATUS = "com.brannen.skynetwidget.STATUS";
    static final String TASKS = "com.brannen.skynetwidget.TASKS";
    static final String VOICE = "com.brannen.skynetwidget.VOICE";
    static final String CHAT = "com.brannen.skynetwidget.CHAT";
    private static final int SPEECH = 9;
    private static final String STATUS_PROMPT = "Status";
    private static final String TASKS_PROMPT = "Show my pending tasks and approval requests. Do not send or approve anything.";
    private EditText draft;
    private boolean pendingLaunch;
    private String action;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        action = getIntent().getAction();
        if (action == null) action = CHAT;
        pendingLaunch = saved == null || !saved.getBoolean("handled");
        if (VOICE.equals(action)) {
            LinearLayout root = Screen.content(this);
            Screen.text(this, root, "Message Skynet", 26, Screen.RED, true);
            Screen.text(this, root, "Review your draft before copying it into your Dot conversation.", 15, Screen.WHITE, false);
            draft = new EditText(this);
            draft.setHint("Your message");
            draft.setTextColor(Screen.WHITE);
            draft.setHintTextColor(Screen.MUTED);
            draft.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE
                | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
            draft.setMinLines(4);
            if (saved != null) draft.setText(saved.getString("draft", ""));
            root.addView(draft, new LinearLayout.LayoutParams(-1,-2));
            Screen.button(this, root, "Dictate", v -> beginSpeech());
            Screen.button(this, root, "Copy draft and open ChatGPT", v -> {
                String message = draft.getText().toString().trim();
                if (message.isEmpty()) {
                    draft.setError("Enter a message first.");
                    return;
                }
                if (ChatGPT.copyAndOpen(this, message)) finish();
            });
            Screen.button(this, root, "Cancel", v -> finish());
        } else {
            // Keep a small, honest activity visible in case opening ChatGPT fails.
            LinearLayout root = Screen.content(this);
            Screen.text(this, root, "SKYNET", 26, Screen.RED, true);
            Screen.text(this, root, "Opening ChatGPT…", 16, Screen.WHITE, false);
            Screen.button(this, root, "Open ChatGPT", v -> { if (ChatGPT.open(this)) finish(); });
            Screen.button(this, root, "Close", v -> finish());
        }
    }

    // Wait for foreground window focus; Android restricts background clipboard use.
    @Override public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (!hasFocus || !pendingLaunch) return;
        pendingLaunch = false;
        if (VOICE.equals(action)) {
            beginSpeech();
        } else if (STATUS.equals(action)) {
            if (ChatGPT.copyAndOpen(this, STATUS_PROMPT)) finish();
        } else if (TASKS.equals(action)) {
            if (ChatGPT.copyAndOpen(this, TASKS_PROMPT)) finish();
        } else {
            if (ChatGPT.open(this)) finish();
        }
    }

    private void beginSpeech() {
        Intent speech = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        speech.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        speech.putExtra(RecognizerIntent.EXTRA_PROMPT, "Message for Skynet");
        speech.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1);
        try {
            startActivityForResult(speech, SPEECH);
        } catch (ActivityNotFoundException | SecurityException unavailable) {
            Toast.makeText(this, "Speech service unavailable. Type your draft instead.", Toast.LENGTH_LONG).show();
            draft.requestFocus();
        }
    }
    @Override protected void onActivityResult(int request, int result, Intent data) {
        super.onActivityResult(request, result, data);
        if (request == SPEECH && result == RESULT_OK && data != null && draft != null) {
            ArrayList<String> matches = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (matches != null && !matches.isEmpty()) {
                String old = draft.getText().toString().trim();
                draft.setText(old.isEmpty() ? matches.get(0) : old + " " + matches.get(0));
                draft.setSelection(draft.length());
            }
        }
    }
    @Override protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putBoolean("handled", !pendingLaunch);
        if (draft != null) out.putString("draft", draft.getText().toString());
    }
}
