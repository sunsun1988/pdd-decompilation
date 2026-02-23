package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.foundation.e;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    public static QuickCall a(String str, com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, long j, c.a aVar) {
        com.xunmeng.pinduoduo.arch.config.internal.d.b().g("has_open_switch", true);
        return d("/api/app/v2/abtest", str, eVar.get(), j, aVar);
    }

    public static QuickCall b(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, List<String> list, long j, boolean z, long j2, c.a aVar) {
        return c(eVar, list, j, z, j2, aVar);
    }

    public static QuickCall c(com.xunmeng.pinduoduo.arch.foundation.a.e<String> eVar, List<String> list, long j, boolean z, long j2, c.a aVar) {
        String str;
        boolean z2;
        String f;
        com.xunmeng.pinduoduo.arch.foundation.e g = com.xunmeng.pinduoduo.arch.foundation.c.c().g();
        boolean c = com.xunmeng.pinduoduo.arch.foundation.c.c().h().c();
        String i = com.xunmeng.pinduoduo.arch.config.m.i(c);
        String b = com.xunmeng.pinduoduo.arch.config.m.d().v().b(c);
        if (!TextUtils.isEmpty(b)) {
            i = b;
        } else if (TextUtils.isEmpty(i)) {
            if (c) {
                str = "meta.pinduoduo.com";
            } else {
                str = "apiv2.hutaojie.com";
            }
            i = str;
        }
        HttpUrl.Builder o = new HttpUrl.Builder().i("https").l(i).o("/api/app/v2/experiment");
        e.a a2 = g.d().a("app_key", eVar.get()).a("version", com.xunmeng.pinduoduo.arch.foundation.c.c().e().e()).a("exp_ver", Long.valueOf(j)).a("support_encrypt", true).a("apk_arch", com.xunmeng.pinduoduo.arch.config.m.d().m()).a("runtime_arch", com.xunmeng.pinduoduo.arch.config.m.d().n()).a("channel", com.xunmeng.pinduoduo.arch.config.m.d().p());
        if (!z && j2 != 0) {
            a2.a("cfg_ver", Long.valueOf(j2));
        }
        if (!com.xunmeng.pinduoduo.arch.config.internal.d.b().h("ab_exp_update_flag", false) && aVar.h().F()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            a2.a("digest", com.pushsdk.a.d);
            f = com.pushsdk.a.d;
        } else {
            f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("exp_ab_digest", com.pushsdk.a.d);
            a2.a("digest", f);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072p5\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), f);
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            com.google.gson.g gVar = new com.google.gson.g();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                gVar.c((String) V.next());
            }
            a2.a("force_update_keys", gVar);
        }
        f(a2);
        e(a2);
        QuickCall.a u = QuickCall.n(o.toString()).E(false).u(a2.c());
        Map<String, String> u2 = com.xunmeng.pinduoduo.arch.config.m.d().u();
        if (u2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072pk", "0");
            return u.L();
        }
        for (Map.Entry<String, String> entry : u2.entrySet()) {
            if (entry.getValue() != null) {
                u.o(entry.getKey(), entry.getValue());
            }
        }
        return u.L();
    }

    private static QuickCall d(String str, String str2, String str3, long j, c.a aVar) {
        boolean z;
        String f;
        com.xunmeng.pinduoduo.arch.foundation.e g = com.xunmeng.pinduoduo.arch.foundation.c.c().g();
        String str4 = com.xunmeng.pinduoduo.arch.config.m.b;
        if (TextUtils.isEmpty(str4)) {
            str4 = "meta.pinduoduo.com";
        }
        HttpUrl r = new HttpUrl.Builder().i("https").l(str4).o(str).r();
        e.a a2 = g.d().a("app_number", str3).a("business_id", str2).a("ab_ver", Long.valueOf(j));
        f(a2);
        if (!com.xunmeng.pinduoduo.arch.config.internal.d.b().h("ab_update_flag", false) && !com.xunmeng.pinduoduo.arch.config.internal.d.b().h("type_invalid", false) && aVar.d().F()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            a2.a("digest", com.pushsdk.a.d);
            f = com.pushsdk.a.d;
        } else {
            f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("ab_digest", com.pushsdk.a.d);
            a2.a("digest", f);
        }
        a2.a("apk_arch", com.xunmeng.pinduoduo.arch.config.m.d().m());
        a2.a("runtime_arch", com.xunmeng.pinduoduo.arch.config.m.d().n());
        a2.a("channel", com.xunmeng.pinduoduo.arch.config.m.d().p());
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072oJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str3, str2, Long.valueOf(j), f);
        return QuickCall.n(r.toString()).E(false).u(a2.c()).L();
    }

    private static void e(e.a aVar) {
        Map<String, String> q = com.xunmeng.pinduoduo.arch.config.m.d().q();
        if (q != null && !q.isEmpty()) {
            Logger.logI("PinRC.HttpHelper", "setExtraInfo mapInfo: " + q, "0");
            for (Map.Entry<String, String> entry : q.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    aVar.a(key, entry.getValue());
                }
            }
        }
    }

    private static void f(e.a aVar) {
        long currentTimeMillis = System.currentTimeMillis();
        Map<String, String> b = k.b();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "get_device_info_cost_time");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "costTime", Long.valueOf(currentTimeMillis2));
        com.xunmeng.pinduoduo.arch.config.m.d().c(10465L, hashMap, null, hashMap2);
        Logger.logI("PinRC.HttpHelper", "getDeviceConfigMap cost time: " + currentTimeMillis2 + ", setDeviceConfigInfo device infos" + b, "0");
        if (b != null) {
            for (Map.Entry<String, String> entry : b.entrySet()) {
                if (entry != null) {
                    aVar.a(entry.getKey(), entry.getValue());
                }
            }
        }
    }
}
