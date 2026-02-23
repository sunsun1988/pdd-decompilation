package com.xunmeng.pinduoduo.g;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.e.d;
import com.aimi.android.common.util.f;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements f {
    private static Boolean j;
    private static Boolean k;
    private static Boolean l;
    private static long m;
    private static Map<String, Boolean> n = new HashMap();

    @Override // com.aimi.android.common.util.f
    public boolean c(Context context) {
        if (context == null) {
            return false;
        }
        if (j == null) {
            Boolean valueOf = Boolean.valueOf(d.a().O());
            j = valueOf;
            if (p.g(valueOf) && com.aimi.android.common.build.b.i()) {
                d.a().l().putBoolean("isFirstInstalled", false).apply();
            }
        }
        return p.g(j);
    }

    @Override // com.aimi.android.common.util.f
    public void e(String str) {
        if (k == null || l == null) {
            String j2 = d.a().j("patch_last_report_version_4240");
            boolean z = true;
            Boolean valueOf = Boolean.valueOf(!l.R(str, j2));
            k = valueOf;
            l = Boolean.valueOf((!p.g(valueOf) || TextUtils.isEmpty(j2)) ? false : false);
            if (p.g(k)) {
                d.a().l().putString("patch_last_report_version_4240", str).apply();
            }
        }
    }

    @Override // com.aimi.android.common.util.f
    public boolean f() {
        if (k == null) {
            e(com.aimi.android.common.build.a.n);
        }
        return p.g(k);
    }

    @Override // com.aimi.android.common.util.f
    public boolean g() {
        if (l == null) {
            e(com.aimi.android.common.build.a.n);
        }
        return p.g(l);
    }

    @Override // com.aimi.android.common.util.f
    public long i() {
        if (m == 0) {
            long e = d.a().e("firstOpenTimeStamp", 0L);
            if (e == 0 && com.aimi.android.common.build.b.i()) {
                e = com.aimi.android.common.build.b.b;
                d.a().l().putLong("firstOpenTimeStamp", e).apply();
            }
            m = e;
        }
        return m;
    }

    private boolean o(String str) {
        Application c = NewBaseApplication.c();
        if (c != null && l.R(str, l.F(c))) {
            return b();
        }
        return true;
    }

    @Override // com.aimi.android.common.util.f
    public boolean a(String str) {
        boolean g;
        boolean z = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (n) {
            Boolean bool = (Boolean) l.h(n, str);
            if (bool == null) {
                com.xunmeng.pinduoduo.mmkv.a m2 = MMKVCompat.m(MMKVModuleSource.Startup, "processStarted", true);
                boolean z2 = m2.getBoolean(str, false);
                if (!z2) {
                    m2.edit().putBoolean(str, true).apply();
                }
                if (!z2) {
                    z = true;
                }
                Boolean valueOf = Boolean.valueOf(z);
                if (p.g(valueOf)) {
                    valueOf = Boolean.valueOf(o(str));
                }
                bool = valueOf;
                l.I(n, str, bool);
            }
            g = p.g(bool);
        }
        return g;
    }

    @Override // com.aimi.android.common.util.f
    public boolean b() {
        return c(NewBaseApplication.c());
    }

    @Override // com.aimi.android.common.util.f
    public void d() {
        if (!com.aimi.android.common.build.b.i()) {
            return;
        }
        j = false;
        if (d.a().O()) {
            d.a().P(false);
        }
    }

    @Override // com.aimi.android.common.util.f
    public void h() {
        if (d.a().e("firstOpenTimeStamp", 0L) == 0 && com.aimi.android.common.build.b.i()) {
            d.a().l().putLong("firstOpenTimeStamp", com.aimi.android.common.build.b.b).apply();
        }
    }
}
