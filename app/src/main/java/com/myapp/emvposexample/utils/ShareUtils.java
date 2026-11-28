package com.myapp.emvposexample.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

import androidx.annotation.NonNull;

import java.util.List;

/**
 * Educational Utility Class: Android Clipboard Manager & System Share Intent Exporter.
 *
 * <p>Provides utilities to copy protocol payload dumps to the system clipboard and export
 * formatted transaction logs via Android system Share Sheets (Intent.ACTION_SEND) or CSV format.</p>
 *
 * @author Android UI & Utilities Group
 */
public class ShareUtils {

    /**
     * Copies text payload to Android System Clipboard and displays a brief Toast notification.
     *
     * @param context Android Context.
     * @param label   Clip label identifier.
     * @param text    Text payload to copy.
     */
    public static void copyToClipboard(@NonNull Context context, String label, String text) {
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard != null && text != null && !text.isEmpty()) {
            // Create ClipData text container
            ClipData clip = ClipData.newPlainText(label != null ? label : "Payment Data", text);
            clipboard.setPrimaryClip(clip);
            // Display feedback Toast notification
            Toast.makeText(context, "Copied to Clipboard", Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * Launches Android System Share Chooser Intent to export text logs via external apps (Email, Messaging, Drive).
     *
     * @param context Android Context.
     * @param subject Share Intent email/message subject header.
     * @param text    Log text body to share.
     */
    public static void shareText(@NonNull Context context, String subject, String text) {
        if (text == null || text.isEmpty()) return;
        // Build Android system ACTION_SEND Intent
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, subject != null ? subject : "EMV & ISO 8583 Log");
        intent.putExtra(Intent.EXTRA_TEXT, text);
        // Launch Chooser modal popup
        context.startActivity(Intent.createChooser(intent, "Share / Export Log"));
    }

    /**
     * Formats transaction log lines into CSV (Comma Separated Values) format and triggers Android Share Intent.
     *
     * @param context  Android Context.
     * @param subject  Share Intent subject header.
     * @param logLines List of transaction trace log lines.
     */
    public static void shareCsvLogs(@NonNull Context context, String subject, List<String> logLines) {
        if (logLines == null || logLines.isEmpty()) return;
        StringBuilder csv = new StringBuilder();
        // Append CSV column headers
        csv.append("INDEX,LOG_LINE\n");
        // Sanitize and wrap each log line into double quotes
        for (int i = 0; i < logLines.size(); i++) {
            String sanitized = logLines.get(i).replace("\"", "\"\"");
            csv.append(i + 1).append(",\"").append(sanitized).append("\"\n");
        }
        shareText(context, subject != null ? subject : "EMV Transaction Log CSV", csv.toString());
    }
}
