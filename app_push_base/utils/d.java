package com.xunmeng.pinduoduo.app_push_base.utils;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static volatile d e;
    private final com.xunmeng.pinduoduo.mmkv.a f = com.xunmeng.pinduoduo.ag.a.d("pushTrackMonitorMmkv", true, "CS");

    public synchronized void b(String str, Map<String, String> map) {
        if (g()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072er", "0");
        } else if (l.M(map) <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072eI", "0");
        } else {
            a aVar = new a();
            aVar.f7715a = str;
            aVar.b = map;
            aVar.c = System.currentTimeMillis();
            i(aVar);
        }
    }

    public synchronized void c(String str) {
        if (g()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072f6", "0");
            return;
        }
        Set<String> h = h();
        String str2 = null;
        Iterator<String> it = h.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            a aVar = (a) JSONFormatUtils.fromJson(next, a.class);
            if (aVar != null && l.R(str, aVar.f7715a)) {
                str2 = next;
                break;
            }
        }
        if (str2 != null) {
            h.remove(str2);
            this.f.putStringSet("msg_params", h);
        }
    }

    public static d a() {
        if (e == null) {
            synchronized (d.class) {
                if (e == null) {
                    e = new d();
                }
            }
        }
        return e;
    }

    private boolean g() {
        if ((!com.aimi.android.common.build.a.f883a && !AbTest.instance().isFlowControl("ab_mmkv_record_show_params_5600", true)) || com.aimi.android.common.build.a.q) {
            return true;
        }
        return false;
    }

    private Set<String> h() {
        return this.f.getStringSet("msg_params", new HashSet());
    }

    private d() {
    }

    private void i(a aVar) {
        Set<String> h = h();
        long currentTimeMillis = System.currentTimeMillis();
        HashSet hashSet = new HashSet();
        for (String str : h) {
            a aVar2 = (a) JSONFormatUtils.fromJson(str, a.class);
            if (aVar2 != null && currentTimeMillis - aVar2.c <= 604800000 && !l.R(aVar.f7715a, aVar2.f7715a)) {
                hashSet.add(str);
            }
        }
        hashSet.add(JSONFormatUtils.toJson(aVar));
        this.f.putStringSet("msg_params", hashSet);
    }

    public Map<String, String> d(String str) {
        if (g()) {
            return new HashMap();
        }
        a aVar = null;
        Iterator<String> it = h().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            a aVar2 = (a) JSONFormatUtils.fromJson(it.next(), a.class);
            if (aVar2 != null && l.R(str, aVar2.f7715a)) {
                aVar = aVar2;
                break;
            }
        }
        if (aVar == null) {
            return new HashMap();
        }
        return aVar.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("msgid")

        /* renamed from: a  reason: collision with root package name */
        String f7715a;
        @SerializedName("params")
        Map<String, String> b;
        @SerializedName("timestamp")
        long c;

        a() {
        }
    }
}
