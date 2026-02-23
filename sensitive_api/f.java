package com.xunmeng.pinduoduo.sensitive_api;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    public static ClipData a(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "58", str);
        return clipboardManager.getPrimaryClip();
    }

    public static ClipDescription b(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "59", str);
        return clipboardManager.getPrimaryClipDescription();
    }

    public static CharSequence c(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "60", str);
        return clipboardManager.getText();
    }

    public static void d(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "61", str);
        clipboardManager.clearPrimaryClip();
    }

    public static void e(ClipboardManager clipboardManager, CharSequence charSequence, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "62", str);
        clipboardManager.setText(charSequence);
    }

    public static void f(ClipboardManager clipboardManager, ClipData clipData, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "63", str);
        clipboardManager.setPrimaryClip(clipData);
    }

    public static boolean g(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "64", str);
        return clipboardManager.hasText();
    }

    public static boolean h(ClipboardManager clipboardManager, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "65", str);
        return clipboardManager.hasPrimaryClip();
    }

    public static void i(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, String str) {
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b("6", "66", str);
        clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
    }
}
