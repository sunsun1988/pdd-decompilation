package com.xunmeng.pinduoduo.x;

import android.graphics.Color;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static int a(int i, float f) {
        return (i & 16777215) | (((int) (f * 255.0f)) << 24);
    }

    public static boolean b(int i, int i2) {
        if ((i & 16777215) == (i2 & 16777215)) {
            return true;
        }
        return false;
    }

    public static int c(String str, int i) {
        try {
            return Color.parseColor(str);
        } catch (Exception unused) {
            return i;
        }
    }
}
