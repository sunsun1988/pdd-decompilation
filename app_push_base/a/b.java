package com.xunmeng.pinduoduo.app_push_base.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private final String i;

    public static b a(String str) {
        return new b("Pdd." + str);
    }

    public void c(String str, Object... objArr) {
        Logger.logI(this.i, str, "0", objArr);
    }

    public void d(String str) {
        Logger.logW(this.i, str, "0");
    }

    public void e(String str) {
        Logger.logE(this.i, str, "0");
    }

    public void f(String str, Object... objArr) {
        Logger.logE(this.i, str, "0", objArr);
    }

    public void g(Throwable th) {
        Logger.e(this.i, th);
    }

    public void h(String str, Throwable th) {
        Logger.e(this.i, str, th);
    }

    public b(String str) {
        this.i = str;
    }

    private void j(String str) {
        if (!TextUtils.isEmpty(str) && l.m(str) >= 2048) {
            int m = 2001 - l.m(this.i);
            while (l.m(str) > m) {
                Logger.logI(this.i, i.b(str, 0, m), "0");
                str = i.a(str, m);
            }
            Logger.logI(this.i, str, "0");
            return;
        }
        Logger.logI(this.i, str, "0");
    }

    public void b(String str) {
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            j(str);
        } else {
            Logger.logI(this.i, str, "0");
        }
    }
}
