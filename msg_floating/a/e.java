package com.xunmeng.pinduoduo.msg_floating.a;

import android.graphics.Rect;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static Rect d;

    public static boolean a(Rect rect, int i, int i2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741X\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d", "0", rect, Integer.valueOf(i), Integer.valueOf(i2));
        if (rect == null) {
            return false;
        }
        return !rect.contains(i, i2);
    }

    public static void c() {
        d = null;
    }

    public static boolean b(float f, float f2, FloatingData floatingData) {
        if (a(d, (int) f, (int) f2) && floatingData != null) {
            com.xunmeng.pinduoduo.msg_floating.biz.j.e(floatingData);
            return true;
        }
        return false;
    }
}
