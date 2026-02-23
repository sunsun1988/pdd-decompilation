package com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private final d e;
    private final d f;
    private final d g;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f8641a = new b();
    }

    private d i(Context context) {
        d dVar = this.e;
        if (dVar != null && dVar.b(context)) {
            return this.e;
        }
        d dVar2 = this.f;
        if (dVar2 != null && dVar2.b(context)) {
            return this.f;
        }
        d dVar3 = this.g;
        if (dVar3 != null && dVar3.b(context)) {
            return this.g;
        }
        return null;
    }

    private b() {
        this.e = h("com.coloros.wallet");
        this.f = h("com.finshell.wallet");
        this.g = h("com.finshell.finance");
    }

    private d h(String str) {
        char c;
        int i = l.i(str);
        if (i != -1763354987) {
            if (i != -825559219) {
                if (i == -801529666 && l.R(str, "com.finshell.finance")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "com.coloros.wallet")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "com.finshell.wallet")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return null;
                }
                return new c();
            }
            return new f();
        }
        return new e();
    }

    public boolean b(Context context) {
        if (i(context) != null) {
            return true;
        }
        return false;
    }

    public String c(Context context) {
        d i = i(context);
        if (i != null) {
            return i.i();
        }
        return com.pushsdk.a.d;
    }

    public boolean d(Context context, String str) {
        d i = i(context);
        if (i == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fq", "0");
            return false;
        }
        String d = i.d();
        String i2 = i.i();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fr\u0005\u0007%s", "0", d);
        if (!TextUtils.isEmpty(d) && !TextUtils.isEmpty(i2)) {
            StringBuilder sb = new StringBuilder(d);
            String str2 = str + "&from=" + l.F(context) + "&channel=sdkprovider";
            sb.append(str2);
            sb.append(h.h("&check=%s&mnhm=goback&isTranslucentBar=true&barFadeIn=true", MD5Utils.digest(str2).toLowerCase()));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FF\u0005\u0007%s", "0", sb.toString());
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(sb.toString()));
                intent.setPackage(i2);
                intent.addFlags(268468224);
                com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.auth_pay.finshellpay.a.a.b_2#a");
                return true;
            } catch (Exception e) {
                Logger.e("Pay.FinShellAppFactory", e);
            }
        }
        return false;
    }

    public static b a() {
        return a.f8641a;
    }
}
