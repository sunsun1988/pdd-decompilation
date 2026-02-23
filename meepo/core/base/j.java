package com.xunmeng.pinduoduo.meepo.core.base;

import com.tencent.mars.xlog.PLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {
    private Map<String, Object> p = new ConcurrentHashMap();

    public void a(String str, Object obj) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ZM\u0005\u0007%s\u0005\u0007%s", "0", str, obj);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, str, obj);
    }

    public void c(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073ZY\u0005\u0007%s", "0", Boolean.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, "HIDE_BACK_BUTTON", Boolean.valueOf(z));
    }

    public void e(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000740n\u0005\u0007%s", "0", Boolean.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.p, "FORBID_NATIVE_HIDE_LOADING", Boolean.valueOf(z));
    }

    public void g(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000740X\u0005\u0007%s", "0", Boolean.valueOf(z));
        a("DISABLE_LOADING", Boolean.valueOf(z));
    }

    public void i(boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007417\u0005\u0007%s", "0", Boolean.valueOf(z));
        a("NEVER_PULL_REFRESH", Boolean.valueOf(z));
    }

    public Object b(String str) {
        return com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
    }

    public boolean d() {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, "HIDE_BACK_BUTTON");
        if (h instanceof Boolean) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h);
        }
        return false;
    }

    public boolean f() {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, "FORBID_NATIVE_HIDE_LOADING");
        if (h instanceof Boolean) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h);
        }
        return false;
    }

    public boolean h() {
        return k("DISABLE_LOADING", false);
    }

    public boolean j() {
        return k("NEVER_PULL_REFRESH", false);
    }

    public boolean k(String str, boolean z) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
        if (h instanceof Boolean) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) h);
        }
        return z;
    }

    public int l(String str, int i) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
        if (h instanceof Integer) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) h);
        }
        return i;
    }

    public long m(String str, long j) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
        if (h instanceof Long) {
            return com.xunmeng.pinduoduo.aop_defensor.p.c((Long) h);
        }
        return j;
    }

    public String n(String str, String str2) {
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, str);
        if (h instanceof String) {
            return (String) h;
        }
        return str2;
    }

    public boolean o() {
        return k("IS_BOTTOM_SHEET_CONTAINER", false);
    }
}
