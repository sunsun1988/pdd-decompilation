package com.xunmeng.pinduoduo.apm.thread.looper;

import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static final ConcurrentHashMap<c, Integer> c = new ConcurrentHashMap<>();

    public static void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VN", "0");
        File d = d();
        if (!l.G(d)) {
            return;
        }
        byte[] i = g.i(d);
        d.delete();
        if (i != null && i.length != 0) {
            String str = new String(i, Charset.forName("UTF-8"));
            if (TextUtils.isEmpty(str)) {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00071Wh", "0");
                return;
            }
            a aVar = (a) JSONFormatUtils.c(str, new TypeToken<a>() { // from class: com.xunmeng.pinduoduo.apm.thread.looper.LooperMonitor$1
            });
            if (aVar != null && aVar.c != null && l.u(aVar.c) != 0 && aVar.b != null && l.u(aVar.b) != 0) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "process", com.aimi.android.common.build.b.c);
                String uuid = UUID.randomUUID().toString();
                for (int i2 = 0; i2 < l.u(aVar.c); i2++) {
                    String str2 = (String) l.y(aVar.c, i2);
                    Map<String, Long> map = (Map) l.y(aVar.b, i2);
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "threadName", str2);
                    l.I(hashMap2, "reportId", uuid);
                    ITracker.PMMReport().customReport(new c.a().q(10655L).l(hashMap).n(hashMap2).o(map).v());
                    Logger.logI("APM.LooperMonitor", "report name:" + str2 + " details:" + map, "0");
                }
                return;
            }
            Logger.logD(com.pushsdk.a.d, "\u0005\u00071Wi", "0");
            return;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071Wd", "0");
    }

    public static void b() {
        String str;
        ConcurrentHashMap<c, Integer> concurrentHashMap = c;
        if (concurrentHashMap.size() == 0) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00071WW", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071WX", "0");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (c cVar : concurrentHashMap.keySet()) {
            Map<String, Long> e = cVar.e();
            String str2 = cVar.f6730a;
            if (l.M(e) > 0 && !TextUtils.isEmpty(str2)) {
                arrayList2.add(e);
                arrayList.add(str2);
                Logger.logI("APM.LooperMonitor", "stat:" + str2 + " info:" + e.toString(), "0");
            }
        }
        a aVar = new a();
        aVar.f6729a = com.aimi.android.common.build.b.h();
        aVar.b = arrayList2;
        aVar.c = arrayList;
        try {
            str = new Gson().toJson(aVar);
        } catch (Throwable th) {
            Logger.e("APM.LooperMonitor", "stat", th);
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00071X1", "0");
            return;
        }
        Logger.logI("APM.LooperMonitor", "stat content is :" + str, "0");
        g.e(d().getAbsolutePath(), str.getBytes(Charset.forName("UTF-8")));
    }

    private static File d() {
        File o = StorageApi.o(SceneType.APM);
        return new File(o, com.aimi.android.common.build.b.c + "_looper_stat_" + com.aimi.android.common.build.a.g);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        long f6729a;
        List<Map<String, Long>> b;
        List<String> c;

        a() {
        }
    }
}
