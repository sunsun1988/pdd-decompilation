package com.xunmeng.pinduoduo.dynamic_so;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ad {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14344a;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14344a, true, 5973);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("dynamic_so_enable_check_md5_when_move_comp_fail_6860", true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14344a, true, 5974);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("dynamic_so_enable_so_black_immediate_6930", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14344a, true, 5975);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.S("true", com.xunmeng.pinduoduo.e.i.b("dynamic_so_enable_opt_assets_so_unzip_6890", "true"));
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f14344a, true, 5976);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.S("true", com.xunmeng.pinduoduo.e.i.b("dynamic_so_enable_assets_so_pending_del_6900", "true"));
    }

    public static boolean f(String str, String str2) {
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f14344a, true, 5977);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return true;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.equals(str, str2)) {
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "\\.");
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str2, "\\.");
            int max = Math.max(com.xunmeng.pinduoduo.aop_defensor.l.m(str), com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            for (int i3 = 0; i3 < max; i3++) {
                if (i3 < k.length) {
                    i = com.xunmeng.pinduoduo.aop_defensor.h.c(k[i3]);
                } else {
                    i = 0;
                }
                if (i3 < k2.length) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.h.c(k2[i3]);
                } else {
                    i2 = 0;
                }
                if (i != i2) {
                    if (i2 <= i) {
                        return false;
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
