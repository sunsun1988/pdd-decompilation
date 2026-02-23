package com.xunmeng.pinduoduo.api_router.interceptor;

import com.aimi.android.common.entity.ForwardProps;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a c;
    private final b d = g();

    public static a a() {
        if (c == null) {
            c = new a();
        }
        return c;
    }

    private b g() {
        return new com.xunmeng.pinduoduo.multitask.a();
    }

    public String b(ForwardProps forwardProps) {
        b bVar = this.d;
        if (bVar == null) {
            return null;
        }
        return bVar.a(forwardProps);
    }

    a() {
        f();
    }

    static {
        e();
    }

    private static void e() {
    }

    private void f() {
    }
}
