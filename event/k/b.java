package com.xunmeng.pinduoduo.event.k;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static long a(String str, long j) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Long.parseLong(str);
            } catch (NumberFormatException unused) {
                com.xunmeng.pinduoduo.event.h.a.d("Event.NumberUtil", "invalid long str %s", str);
                return j;
            }
        }
        return j;
    }
}
