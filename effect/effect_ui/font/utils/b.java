package com.xunmeng.pinduoduo.effect.effect_ui.font.utils;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static final String b = "effect." + c();

    public static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.startsWith("effect.")) {
                return b + str;
            }
            return str;
        }
        return b;
    }

    private static String c() {
        return "effect_ui.";
    }
}
