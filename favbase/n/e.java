package com.xunmeng.pinduoduo.favbase.n;

import android.graphics.drawable.Drawable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class e {
    private final Map<String, Drawable> d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final e f15196a = new e();
    }

    public void b(String str, Drawable drawable) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.d, str) == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, drawable);
        }
    }

    public Drawable c(String str) {
        return (Drawable) com.xunmeng.pinduoduo.aop_defensor.l.h(this.d, str);
    }

    private e() {
        this.d = new HashMap();
    }

    public static e a() {
        return a.f15196a;
    }
}
