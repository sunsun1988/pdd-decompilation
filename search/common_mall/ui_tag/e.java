package com.xunmeng.pinduoduo.search.common_mall.ui_tag;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class e {
    public static int a(d dVar, int i, int i2) {
        if (i <= 0) {
            return 0;
        }
        return i2;
    }

    public static int b(d dVar, g gVar) {
        if (gVar.k() > 0) {
            return gVar.k();
        }
        return dVar.e();
    }

    public static int c(d dVar, g gVar) {
        int i = dVar.i();
        try {
            if (!TextUtils.isEmpty(gVar.l())) {
                return Color.parseColor(gVar.l());
            }
            return i;
        } catch (Exception unused) {
            return i;
        }
    }

    public static void e(d dVar, View view, int i, int i2) {
    }

    public static int d(d dVar) {
        return 12;
    }

    public static double f(d dVar) {
        return 1.0d;
    }
}
