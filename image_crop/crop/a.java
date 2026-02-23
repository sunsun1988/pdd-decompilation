package com.xunmeng.pinduoduo.image_crop.crop;

import android.graphics.Rect;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static float a(float f, float f2, float f3, float f4) {
        return (f3 - f) / (f4 - f2);
    }

    public static float c(float f, float f2, float f3, float f4) {
        return f2 - (f4 * (f3 - f));
    }

    public static float d(float f, float f2, float f3, float f4) {
        return f3 - ((f2 - f) / f4);
    }

    public static float e(float f, float f2, float f3, float f4) {
        return (f4 * (f3 - f2)) + f;
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f3 - f) / f4) + f2;
    }

    public static float g(float f, float f2, float f3) {
        return f3 * (f2 - f);
    }

    public static float h(float f, float f2, float f3) {
        return (f2 - f) / f3;
    }

    public static float b(Rect rect) {
        return rect.width() / rect.height();
    }
}
