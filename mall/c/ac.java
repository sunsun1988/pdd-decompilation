package com.xunmeng.pinduoduo.mall.c;

import android.graphics.Color;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ac {
    public static int b(String str) {
        return com.xunmeng.pinduoduo.x.a.c(str, -1);
    }

    public static int a(String str, String str2) {
        try {
            try {
                return Color.parseColor(str);
            } catch (Exception unused) {
                return Color.parseColor(str2);
            }
        } catch (Exception unused2) {
            return -1;
        }
    }
}
