package com.xunmeng.pinduoduo.social.common.side;

import android.graphics.drawable.Drawable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static Drawable a(Drawable drawable, int i) {
        if (drawable != null && i != 0) {
            Drawable o = android.support.v4.graphics.drawable.a.o(drawable.mutate());
            android.support.v4.graphics.drawable.a.f(o, i);
            return o;
        }
        return drawable;
    }
}
