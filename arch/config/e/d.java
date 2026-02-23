package com.xunmeng.pinduoduo.arch.config.e;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private final String i;
    private String j;
    private String k;

    private static boolean l(String str) {
        return com.xunmeng.pinduoduo.arch.foundation.b.e.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 4, 10), a.r());
    }

    private static boolean m(String str) {
        return n(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 3, 4));
    }

    public static d a() {
        return new d("0");
    }

    private static boolean n(String str) {
        return com.xunmeng.pinduoduo.arch.foundation.b.e.c(str, "0");
    }

    public boolean b() {
        return c(this.i);
    }

    public String e() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = com.xunmeng.pinduoduo.aop_defensor.i.b(this.i, 4, 10);
        }
        return this.j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return TextUtils.equals(this.i, ((d) obj).g());
        }
        return false;
    }

    public String f() {
        if (TextUtils.isEmpty(this.k)) {
            this.k = com.xunmeng.pinduoduo.aop_defensor.i.a(this.i, 10);
        }
        return this.k;
    }

    public int hashCode() {
        return l.i(this.i);
    }

    public d(String str) {
        if (str != null) {
            this.i = l.l(str);
        } else {
            this.i = "0";
        }
    }

    public static boolean c(String str) {
        if (l.m(str) != 18) {
            Logger.logD("PinRC.CvParser", "Invalid cv. wrong length " + str, "0");
            return false;
        }
        boolean c = com.xunmeng.pinduoduo.arch.foundation.c.c().h().c();
        if ((!c || !m(str)) && (c || m(str))) {
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072q6\u0005\u0007%s\u0005\u0007%s", "0", str, String.valueOf(c));
        return false;
    }

    public static boolean d(String str, boolean z) {
        if (!c(str)) {
            return false;
        }
        if (z) {
            boolean l = l(str);
            if (!l) {
                Logger.logI("PinRC.CvParser", "Invalid CV. app version not match. Cv:" + str + "; appVer: " + a.r(), "0");
            }
            return l;
        }
        return true;
    }

    private int o(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Throwable unused) {
            Logger.logE("PinRC.CvParser", "asInt error: " + str, "0");
            return 0;
        }
    }

    public boolean h(d dVar) {
        int o = o(e());
        int o2 = o(dVar.e());
        if (o > o2) {
            return true;
        }
        if (o == o2 && o(f()) > o(dVar.f())) {
            return true;
        }
        return false;
    }

    public String g() {
        return this.i;
    }
}
