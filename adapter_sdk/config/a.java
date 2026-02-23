package com.xunmeng.pinduoduo.adapter_sdk.config;

import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    static final Map<String, C0325a> f6046a = new ConcurrentHashMap();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.adapter_sdk.config.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0325a implements d {

        /* renamed from: a  reason: collision with root package name */
        public final IBotConfigChangeListener f6047a;

        @Override // com.xunmeng.core.config.d
        public void onConfigChanged(String str, String str2, String str3) {
            this.f6047a.onConfigChanged(str, str2, str3);
        }

        public C0325a(IBotConfigChangeListener iBotConfigChangeListener) {
            this.f6047a = iBotConfigChangeListener;
        }
    }

    public static boolean b(String str, IBotConfigChangeListener iBotConfigChangeListener) {
        Map<String, C0325a> map = f6046a;
        if (!map.containsKey(str)) {
            C0325a c0325a = new C0325a(iBotConfigChangeListener);
            l.I(map, str, c0325a);
            return Configuration.getInstance().registerListener(str, c0325a);
        }
        return true;
    }

    public static boolean c(String str, IBotConfigChangeListener iBotConfigChangeListener) {
        d dVar = (d) l.h(f6046a, str);
        if (dVar != null && Configuration.getInstance().unregisterListener(str, dVar)) {
            return true;
        }
        return false;
    }

    public static String d(String str, String str2) {
        return Configuration.getInstance().getConfiguration(str, str2);
    }
}
