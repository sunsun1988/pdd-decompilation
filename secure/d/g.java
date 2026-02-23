package com.xunmeng.pinduoduo.secure.d;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private static Boolean f;
    private static Boolean g;
    private static Boolean h;
    private static Boolean i;

    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        return AbTest.isTrue("ab_secure_app_list_below_android5_6710", true);
    }

    public static boolean b() {
        if (f == null) {
            f = Boolean.valueOf(AbTest.isTrue("ab_secure_gas_6840", true));
        }
        return p.g(f);
    }

    public static boolean c() {
        if (g == null) {
            g = Boolean.valueOf(AbTest.isTrue("ab_secure_sign_openlog_6910", true));
        }
        return p.g(g);
    }

    public static boolean d() {
        if (h == null) {
            h = Boolean.valueOf(AbTest.isTrue("ab_secure_srt_6840", true));
        }
        return p.g(h);
    }

    public static boolean e() {
        if (i == null) {
            i = Boolean.valueOf(AbTest.isTrue("ab_secure_app_label_6920", true));
        }
        return p.g(i);
    }
}
