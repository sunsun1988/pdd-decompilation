package com.xunmeng.pinduoduo.common_upgrade;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13855a;
    private static volatile a d;
    private final boolean e = AbTest.instance().isFlowControl("ab_upgrade_setting_request_enabled_5350", true);

    public static a b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f13855a, true, 5883);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    private a() {
    }

    public boolean c() {
        return this.e;
    }
}
