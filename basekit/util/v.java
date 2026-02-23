package com.xunmeng.pinduoduo.basekit.util;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class v {
    public static void a(Context context, View view) {
        InputMethodManager inputMethodManager;
        if (context != null && view != null && (inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void b(Context context, View view) {
        InputMethodManager inputMethodManager;
        if (context != null && view != null && (inputMethodManager = (InputMethodManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "input_method")) != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }
}
