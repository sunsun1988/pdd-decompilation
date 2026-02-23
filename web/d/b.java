package com.xunmeng.pinduoduo.web.d;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Iterator;
import meco.util.PathHelper;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static Boolean e;
    private meco.cookie.a d;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static b f25954a = new b();
    }

    private static String h(String[] strArr, String str) {
        String str2 = com.pushsdk.a.d;
        for (String str3 : strArr) {
            if (!TextUtils.isEmpty(str2)) {
                str2 = str2 + "; ";
            }
            String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str3, "=");
            if (k.length == 2 && TextUtils.equals(k[0], "PDDAccessToken")) {
                k[1] = str;
                str2 = str2 + k[0] + "=" + k[1];
            } else {
                str2 = str2 + str3;
            }
        }
        return str2;
    }

    public static boolean b() {
        boolean z;
        Boolean bool = e;
        if (bool != null) {
            return p.g(bool);
        }
        meco.cookie.a.e(new com.xunmeng.pinduoduo.web.d.a.c());
        if (meco.cookie.a.d(PathHelper.getMecoCookiePath(NewBaseApplication.getContext())) == meco.cookie.a.b) {
            z = true;
        } else {
            z = false;
        }
        Boolean valueOf = Boolean.valueOf(z);
        e = valueOf;
        return p.g(valueOf);
    }

    private static String g() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new d().f());
        String str = com.pushsdk.a.d;
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (!TextUtils.isEmpty(str2)) {
                String g = d.g(str2);
                if (!TextUtils.isEmpty(g)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Rk\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(com.aimi.android.common.auth.b.K()), g);
                    if (!TextUtils.isEmpty(str)) {
                        str = str + "; ";
                    }
                    str = str + g;
                }
            }
        }
        return str;
    }

    private b() {
        if (b()) {
            this.d = meco.cookie.a.f();
        }
    }

    private static String f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075PP", "0");
            return g();
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(str, "; ");
        String str3 = com.pushsdk.a.d;
        String str4 = str3;
        String str5 = str4;
        for (String str6 : k) {
            String[] k2 = com.xunmeng.pinduoduo.aop_defensor.l.k(str6, "=");
            if (TextUtils.equals(k2[0], "PDDAccessToken")) {
                if (k2.length == 2) {
                    str5 = k2[1];
                } else {
                    str5 = com.pushsdk.a.d;
                }
            } else if (TextUtils.equals(k2[0], "pdd_user_id")) {
                if (k2.length == 2) {
                    str3 = k2[1];
                } else {
                    str3 = com.pushsdk.a.d;
                }
            } else if (TextUtils.equals(k2[0], "pdd_user_uin")) {
                if (k2.length == 2) {
                    str4 = k2[1];
                } else {
                    str4 = com.pushsdk.a.d;
                }
            }
        }
        String g = com.aimi.android.common.auth.b.g();
        String N = com.aimi.android.common.auth.b.N();
        String f = com.aimi.android.common.auth.b.f();
        if (!TextUtils.equals(str3, g)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Q1\u0005\u0007%s\u0005\u0007%s", "0", str3, g);
            return g();
        } else if (!TextUtils.equals(str4, N)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QC\u0005\u0007%s\u0005\u0007%s", "0", str4, N);
            return g();
        } else if (!TextUtils.equals(str5, f)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QD\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.util.b.e(str5), com.aimi.android.common.util.b.e(f));
            return h(k, f);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075QN\u0005\u0007%s", "0", str);
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c(String str, String str2) {
        if (b()) {
            return f(this.d.g(str), str2);
        }
        return f(com.pushsdk.a.d, str2);
    }

    public static b a() {
        return a.f25954a;
    }
}
