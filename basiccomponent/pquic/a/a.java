package com.xunmeng.pinduoduo.basiccomponent.pquic.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basiccomponent.pquic.jni.structure.SessionInfo;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static final List<String> c = Collections.singletonList("quic.pinduoduo.com");

    public static void b(String str, SessionInfo sessionInfo) {
        if (str != null && !str.isEmpty() && sessionInfo != null && sessionInfo.session != null) {
            synchronized (a.class) {
                if (!c.contains(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.Network, "mmkv_pquic_session_cache_63100", true);
                if (m != null) {
                    m.putString(str, new Gson().toJson(sessionInfo));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072MH\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                if (m != null) {
                    m.m();
                }
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072MF", "0");
    }

    private static void d(String str) {
        if (str != null && !str.isEmpty()) {
            synchronized (a.class) {
                long currentTimeMillis = System.currentTimeMillis();
                com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.Network, "mmkv_pquic_session_cache_63100", true);
                if (m != null) {
                    com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.n(str, (SessionInfo) new Gson().fromJson(m.getString(str, com.pushsdk.a.d), (Class<Object>) SessionInfo.class));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nh\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                }
                if (m != null) {
                    m.m();
                }
            }
        }
    }

    public static void a() {
        if (!com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.c()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072M7", "0");
            return;
        }
        Iterator V = l.V(c);
        while (V.hasNext()) {
            d((String) V.next());
        }
    }
}
