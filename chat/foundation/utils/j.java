package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.graphics.Color;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static int a(String str) {
        return b(str, -1);
    }

    public static int c(float f, int i) {
        return (Math.min(255, Math.max(0, (int) (f * 255.0f))) << 24) + (i & 16777215);
    }

    public static int b(String str, int i) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Color.parseColor(str);
            } catch (IllegalArgumentException unused) {
                PLog.logE("ChatColorUtil", " color parse error, color string: " + str, "0");
            }
        }
        return i;
    }
}
