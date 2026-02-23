package com.xunmeng.pinduoduo.permission.a;

import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19041a;

    public static boolean b() {
        e c = com.android.efix.d.c(new Object[0], null, f19041a, true, 10444);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.e.e.c("ab_adapter_t_write_storage_per", true) || !com.aimi.android.common.build.a.Y();
    }

    public static boolean c() {
        e c = com.android.efix.d.c(new Object[0], null, f19041a, true, 10446);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return h.g(i.b("ab_permission_new_location_checker_6690", "true"));
    }

    public static boolean d() {
        e c = com.android.efix.d.c(new Object[0], null, f19041a, true, 10448);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_permission_use_color_os_permission_opt_6990", false);
    }
}
