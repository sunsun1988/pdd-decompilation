package com.xunmeng.pinduoduo.lego.v8.list;

import android.content.Context;
import android.support.v7.widget.aa;
import android.util.DisplayMetrics;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class w extends aa {
    public static w I(Context context, final int i, final String str, final float f) {
        return new w(context) { // from class: com.xunmeng.pinduoduo.lego.v8.list.w.1
            @Override // android.support.v7.widget.aa
            public int p(int i2, int i3, int i4, int i5, int i6) {
                if (i6 != -1) {
                    if (i6 != 0) {
                        if (i6 == 1) {
                            return i5 - i3;
                        }
                        throw com.xunmeng.el.v8.function.d.c(str, "snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
                    }
                    int i7 = i4 - i2;
                    if (i7 > 0) {
                        return i7;
                    }
                    int i8 = i5 - i3;
                    if (i8 < 0) {
                        return i8;
                    }
                    return 0;
                }
                return (i4 + i) - i2;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                float f2 = f;
                if (f2 <= 0.0f) {
                    return super.j(displayMetrics);
                }
                return f2 / displayMetrics.densityDpi;
            }
        };
    }

    public w(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.widget.aa
    public int m() {
        return -1;
    }

    @Override // android.support.v7.widget.aa
    protected int n() {
        return -1;
    }
}
