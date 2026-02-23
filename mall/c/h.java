package com.xunmeng.pinduoduo.mall.c;

import android.animation.ValueAnimator;
import com.xunmeng.core.log.Logger;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private static Field d() throws NoSuchFieldException {
        Field declaredField = ValueAnimator.class.getDeclaredField("sDurationScale");
        declaredField.setAccessible(true);
        return declaredField;
    }

    public static void a() {
        if (c() == 0.0f) {
            b();
        }
    }

    private static void b() {
        try {
            d().setFloat(null, 1.0f);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Tf", "0");
        }
    }

    private static float c() {
        try {
            return d().getFloat(null);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073TH", "0");
            return -1.0f;
        }
    }
}
