package com.xunmeng.pinduoduo.arch.vita.inner;

import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.fs.b.a;
import com.xunmeng.pinduoduo.arch.vita.inner.k;
import com.xunmeng.pinduoduo.arch.vita.model.CompDailyUsageStatisticsInfo;
import com.xunmeng.pinduoduo.arch.vita.model.CompResourceVisitInfo;
import com.xunmeng.pinduoduo.arch.vita.model.CompResourceVisitStatisticsInfo;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    private static volatile k w;
    private com.xunmeng.pinduoduo.arch.vita.p.a j;
    private com.xunmeng.pinduoduo.arch.vita.p.a k;
    private Map<String, CompResourceVisitStatisticsInfo> p;
    private Map<String, CompDailyUsageStatisticsInfo> q;
    private com.xunmeng.pinduoduo.arch.vita.p.a r;
    private com.xunmeng.pinduoduo.arch.vita.p.a s;
    private com.xunmeng.pinduoduo.arch.vita.p.a t;
    private boolean x;
    private final a.InterfaceC0470a y;
    private final String l = "_buildNo";
    private final String m = "_size";
    private final Map<String, Set<String>> n = new ConcurrentHashMap();
    private final Map<String, CompResourceVisitInfo> o = new ConcurrentHashMap();
    private boolean u = false;
    private boolean v = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.inner.k$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass3 implements a.InterfaceC0470a {
        AnonymousClass3() {
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void b(final LocalComponentInfo localComponentInfo, final boolean z) {
            HandlerBuilder.shareHandler(ThreadBiz.BS).post("CompResourceVisitHelper#updateCompId", new Runnable(this, z, localComponentInfo) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.n

                /* renamed from: a  reason: collision with root package name */
                private final k.AnonymousClass3 f8537a;
                private final boolean b;
                private final LocalComponentInfo c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8537a.c(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8537a = this;
                    this.b = z;
                    this.c = localComponentInfo;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(boolean z, LocalComponentInfo localComponentInfo) {
            if (z) {
                k.this.e(localComponentInfo.uniqueName);
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.b(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.c(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.e(this, localComponentInfo, localComponentInfo2, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void d(LocalComponentInfo localComponentInfo, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.a(this, localComponentInfo, z);
        }

        @Override // com.xunmeng.pinduoduo.arch.vita.fs.b.a.InterfaceC0470a
        public void h(LocalComponentInfo localComponentInfo, boolean z) {
            com.xunmeng.pinduoduo.arch.vita.fs.b.c.f(this, localComponentInfo, z);
        }
    }

    private synchronized void G(Map<String, CompResourceVisitInfo> map) {
        LocalComponentInfo localComponentInfo;
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Co", "0");
        } else if (!com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Cp", "0");
        } else {
            if (!B().getBoolean("comp_visit_statistics_reset_5580", false)) {
                B().remove("comp_visit_statistics");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Cq", "0");
                B().putBoolean("comp_visit_statistics_reset_5580", true).commit();
            }
            if (this.p == null) {
                String a2 = B().a("comp_visit_statistics");
                if (!TextUtils.isEmpty(a2)) {
                    this.p = (Map) com.xunmeng.pinduoduo.arch.vita.utils.o.c(a2, new TypeToken<Map<String, CompResourceVisitStatisticsInfo>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.c_2$2
                    }.getType());
                } else {
                    this.p = new HashMap();
                }
                ArrayList<String> arrayList = new ArrayList();
                List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
                HashMap hashMap = new HashMap();
                for (LocalComponentInfo localComponentInfo2 : v) {
                    if (localComponentInfo2 != null && !TextUtils.isEmpty(localComponentInfo2.uniqueName)) {
                        hashMap.put(localComponentInfo2.uniqueName, localComponentInfo2);
                    }
                }
                for (Map.Entry<String, CompResourceVisitStatisticsInfo> entry : this.p.entrySet()) {
                    CompResourceVisitStatisticsInfo value = entry.getValue();
                    if (value != null) {
                        value.setCodeStartCount(value.getCodeStartCount() + 1);
                        if (!hashMap.containsKey(value.getCompId())) {
                            arrayList.add(value.getCompId());
                        }
                    }
                }
                for (String str : arrayList) {
                    this.p.remove(str);
                }
                for (Map.Entry<String, CompResourceVisitInfo> entry2 : map.entrySet()) {
                    String key = entry2.getKey();
                    CompResourceVisitInfo value2 = entry2.getValue();
                    if (!TextUtils.isEmpty(key) && value2 != null && (localComponentInfo = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, key)) != null) {
                        if (localComponentInfo.upgradeType != 0) {
                            this.p.remove(key);
                        } else {
                            CompResourceVisitStatisticsInfo compResourceVisitStatisticsInfo = (CompResourceVisitStatisticsInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.p, key);
                            if (compResourceVisitStatisticsInfo == null) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072CA\u0005\u0007%s", "0", key);
                                compResourceVisitStatisticsInfo = new CompResourceVisitStatisticsInfo();
                                compResourceVisitStatisticsInfo.setCompId(key);
                                compResourceVisitStatisticsInfo.setCodeStartCount(1);
                                this.p.put(key, compResourceVisitStatisticsInfo);
                            }
                            if (value2.isVisited()) {
                                compResourceVisitStatisticsInfo.setVisitCount(compResourceVisitStatisticsInfo.getVisitCount() + 1);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072CW\u0005\u0007%s\u0005\u0007%d", "0", key, Integer.valueOf(compResourceVisitStatisticsInfo.getVisitCount()));
                            }
                        }
                    }
                }
                H();
            }
        }
    }

    private synchronized void J() {
        int i;
        if (this.u) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072EQ", "0");
            return;
        }
        B().remove("comp_visit").commit();
        C().clear().commit();
        C().putBoolean("comp_visit_flag", true).commit();
        List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
        if (v == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072ER", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(v);
        while (true) {
            i = 0;
            if (!V.hasNext()) {
                break;
            }
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            if (localComponentInfo != null) {
                CompResourceVisitInfo compResourceVisitInfo = new CompResourceVisitInfo();
                compResourceVisitInfo.setVersion(localComponentInfo.version);
                compResourceVisitInfo.setVisited(false);
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                try {
                    for (String str : com.xunmeng.pinduoduo.arch.vita.b.a.g().s(localComponentInfo.dirName, localComponentInfo.uniqueName, localComponentInfo.version)) {
                        if (!str.endsWith("/") && !str.endsWith(".manifest") && !str.endsWith(".md5checker")) {
                            concurrentHashMap.put(str, false);
                        }
                    }
                    compResourceVisitInfo.setResourceVisitInfo(concurrentHashMap);
                    this.o.put(localComponentInfo.uniqueName, compResourceVisitInfo);
                    C().putString(localComponentInfo.uniqueName, N(compResourceVisitInfo)).commit();
                } catch (Exception e) {
                    Logger.e("Vita.CompResourceVisitHelper", "initCompResourceInfo exception", e);
                }
            }
        }
        this.u = true;
        C().putBoolean("comp_visit_flag", false).commit();
        String[] b = C().b();
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.M(this.o));
        if (b != null) {
            i = b.length;
        }
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(v));
        Logger.logI("Vita.CompResourceVisitHelper", "initCompResourceInfo compVisitMap size: %d compResourceVisitRatioMMKV size: %d local size: %d", "0", objArr);
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a A() {
        if (!this.x) {
            return null;
        }
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.k;
        if (aVar != null) {
            return aVar;
        }
        synchronized (k.class) {
            if (this.k == null) {
                this.k = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_manual_comp_offline_comp_info_index", false, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072yP\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.k;
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a B() {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        synchronized (k.class) {
            if (this.r == null) {
                this.r = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("comp_resource_visit", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072z2\u0005\u0007%s\u0005\u0007%s", "0", "comp_resource_visit", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.r;
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a C() {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.s;
        if (aVar != null) {
            return aVar;
        }
        synchronized (k.class) {
            if (this.s == null) {
                this.s = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("comp_resource_visit_ratio", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zj\u0005\u0007%s\u0005\u0007%s", "0", "comp_resource_visit_ratio", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.s;
    }

    private synchronized void D() {
        if (this.v) {
            return;
        }
        this.v = true;
        if (com.xunmeng.pinduoduo.arch.vita.b.a.d().j().b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zC", "0");
        } else if (!com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072zW", "0");
        } else {
            String[] b = C().b();
            if (b != null && b.length > 0) {
                if (C().getBoolean("comp_visit_flag", false)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072zY", "0");
                    return;
                }
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (String str : b) {
                    if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "comp_visit_flag")) {
                        String a2 = C().a(str);
                        if (TextUtils.isEmpty(a2)) {
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ae\u0005\u0007%s", "0", str);
                        } else {
                            CompResourceVisitInfo compResourceVisitInfo = (CompResourceVisitInfo) com.xunmeng.pinduoduo.arch.vita.utils.o.d(a2, CompResourceVisitInfo.class);
                            if (compResourceVisitInfo == null) {
                                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Az", "0");
                            } else {
                                com.xunmeng.pinduoduo.aop_defensor.l.I(concurrentHashMap, str, compResourceVisitInfo);
                                HashMap hashMap = new HashMap();
                                HashMap hashMap2 = new HashMap();
                                HashMap hashMap3 = new HashMap();
                                HashMap hashMap4 = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "usedRate");
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isUsed", compResourceVisitInfo.isVisited() + com.pushsdk.a.d);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "version", compResourceVisitInfo.getVersion());
                                I(str, compResourceVisitInfo.getResourceVisitInfo(), hashMap3, hashMap4);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072AK\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
                                com.xunmeng.pinduoduo.arch.vita.utils.m.c("relativeAccessRate", hashMap, hashMap2, hashMap3, null);
                            }
                        }
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072yW", "0");
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ba\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(b.length), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.M(concurrentHashMap)));
                G(concurrentHashMap);
                F(concurrentHashMap);
                O();
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072zX", "0");
        }
    }

    private String E(int i) {
        if (i <= 15) {
            return i + com.pushsdk.a.d;
        } else if (i <= 30) {
            return ">15";
        } else {
            if (i <= 60) {
                return ">30";
            }
            if (i <= 90) {
                return ">60";
            }
            return ">90";
        }
    }

    private synchronized void F(Map<String, CompResourceVisitInfo> map) {
        int i;
        LocalComponentInfo localComponentInfo;
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bb", "0");
        } else if (!com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bc", "0");
        } else if (this.q == null) {
            String a2 = B().a("comp_daily_usage_statistics");
            if (!TextUtils.isEmpty(a2)) {
                this.q = (Map) com.xunmeng.pinduoduo.arch.vita.utils.o.c(a2, new TypeToken<Map<String, CompDailyUsageStatisticsInfo>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.c_2$1
                }.getType());
            } else {
                this.q = new HashMap();
            }
            List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
            HashMap hashMap = new HashMap();
            for (LocalComponentInfo localComponentInfo2 : v) {
                if (localComponentInfo2 != null && !TextUtils.isEmpty(localComponentInfo2.uniqueName)) {
                    hashMap.put(localComponentInfo2.uniqueName, localComponentInfo2);
                }
            }
            ArrayList<String> arrayList = new ArrayList();
            Iterator<Map.Entry<String, CompDailyUsageStatisticsInfo>> it = this.q.entrySet().iterator();
            while (true) {
                i = 1;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, CompDailyUsageStatisticsInfo> next = it.next();
                CompDailyUsageStatisticsInfo value = next.getValue();
                String key = next.getKey();
                if (value != null && !hashMap.containsKey(key)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Bx\u0005\u0007%s", "0", key);
                    arrayList.add(key);
                }
            }
            for (String str : arrayList) {
                this.q.remove(str);
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (Map.Entry<String, CompResourceVisitInfo> entry : map.entrySet()) {
                String key2 = entry.getKey();
                CompResourceVisitInfo value2 = entry.getValue();
                if (!TextUtils.isEmpty(key2) && value2 != null && (localComponentInfo = (LocalComponentInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, key2)) != null) {
                    CompDailyUsageStatisticsInfo compDailyUsageStatisticsInfo = (CompDailyUsageStatisticsInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.q, key2);
                    if (compDailyUsageStatisticsInfo == null) {
                        Object[] objArr = new Object[i];
                        objArr[0] = key2;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072BR\u0005\u0007%s", "0", objArr);
                        compDailyUsageStatisticsInfo = new CompDailyUsageStatisticsInfo();
                        this.q.put(key2, compDailyUsageStatisticsInfo);
                    }
                    compDailyUsageStatisticsInfo.setColdCount(compDailyUsageStatisticsInfo.getColdCount() + i);
                    boolean isVisited = value2.isVisited();
                    if (isVisited && !compDailyUsageStatisticsInfo.isUsed()) {
                        compDailyUsageStatisticsInfo.setUsed(isVisited);
                    }
                    if (currentTimeMillis - compDailyUsageStatisticsInfo.getTime() >= 86400000) {
                        int days = compDailyUsageStatisticsInfo.getDays();
                        boolean isUsed = compDailyUsageStatisticsInfo.isUsed();
                        if (isUsed == compDailyUsageStatisticsInfo.isLastUsed()) {
                            compDailyUsageStatisticsInfo.reset(days + i);
                        } else {
                            compDailyUsageStatisticsInfo.setLastUsed(isUsed);
                            compDailyUsageStatisticsInfo.reset(i);
                        }
                        compDailyUsageStatisticsInfo.setUsed(false);
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        hashMap2.put("compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(key2));
                        hashMap2.put("isUsed", isUsed + com.pushsdk.a.d);
                        hashMap2.put("days", E(compDailyUsageStatisticsInfo.getDays()));
                        hashMap3.put("version", localComponentInfo.version);
                        com.xunmeng.pinduoduo.arch.vita.utils.m.c("dailyUsageReport", hashMap2, hashMap3, hashMap4, null);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072C7\u0005\u0007%s\u0005\u0007%d\u0005\u0007%b", "0", key2, Integer.valueOf(compDailyUsageStatisticsInfo.getDays()), Boolean.valueOf(isUsed));
                        a.c().h(key2);
                    }
                    i = 1;
                }
            }
            B().putString("comp_daily_usage_statistics", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.q)).commit();
            a.c().i();
        }
    }

    private void H() throws JSONException {
        int i;
        int i2;
        Iterator<Map.Entry<String, CompResourceVisitStatisticsInfo>> it;
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        if (h == null) {
            B().putString("comp_visit_statistics", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.p)).commit();
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072CX", "0");
            return;
        }
        String b = h.b("component.clean_manual_components_interval_times", "{}");
        String b2 = h.b("component.deletable_manual_components", "{}");
        JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(b);
        JSONObject a3 = com.xunmeng.pinduoduo.aop_defensor.k.a(b2);
        int optInt = a2.optInt("inspectInterval", 7);
        int optInt2 = a2.optInt("invokeTimes", 50);
        if (optInt > 0 && optInt2 > 0) {
            String str = com.aimi.android.common.build.a.h;
            Iterator<Map.Entry<String, CompResourceVisitStatisticsInfo>> it2 = this.p.entrySet().iterator();
            while (it2.hasNext()) {
                CompResourceVisitStatisticsInfo value = it2.next().getValue();
                if (value.getVisitCount() != 0) {
                    if (this.x) {
                        M(value.getCompId());
                    }
                } else {
                    if (value.getCodeStartCount() >= optInt2 && System.currentTimeMillis() - value.getTime() >= optInt * 24 * 3600 * 1000) {
                        String compId = value.getCompId();
                        String c = com.xunmeng.pinduoduo.arch.vita.b.a.g().c(compId);
                        if (c == null) {
                            c = com.pushsdk.a.d;
                        }
                        long k = com.xunmeng.pinduoduo.arch.vita.b.a.g().k(compId, com.xunmeng.pinduoduo.arch.vita.b.a.g().j(compId));
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        i = optInt2;
                        HashMap hashMap3 = new HashMap();
                        i2 = optInt;
                        it = it2;
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(compId));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "noVisitManualComp");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "size", Float.valueOf(((float) k) / 1024.0f));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "version", c);
                        com.xunmeng.pinduoduo.arch.vita.utils.m.c("deletableManualComponents", hashMap, hashMap2, hashMap3, null);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Du\u0005\u0007%s", "0", compId);
                        if (!this.x) {
                            value.reset();
                        }
                        String optString = a3.optString(compId, null);
                        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(str)) {
                            if (this.x && com.xunmeng.pinduoduo.arch.vita.utils.z.i(str, optString)) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072DJ\u0005\u0007%s", "0", compId);
                                if (!com.xunmeng.pinduoduo.arch.vita.b.a.d().j().b() && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) K(compId).first)) {
                                    value.reset();
                                }
                            } else {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072E1", "0");
                            }
                        }
                    } else {
                        i = optInt2;
                        i2 = optInt;
                        it = it2;
                    }
                    optInt2 = i;
                    optInt = i2;
                    it2 = it;
                }
            }
            B().putString("comp_visit_statistics", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.p)).commit();
            if (this.x) {
                L();
                return;
            }
            return;
        }
        B().putString("comp_visit_statistics", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.p)).commit();
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072Db", "0");
    }

    private String N(CompResourceVisitInfo compResourceVisitInfo) {
        if (compResourceVisitInfo == null) {
            return com.pushsdk.a.d;
        }
        try {
            return com.xunmeng.pinduoduo.arch.vita.utils.o.b(compResourceVisitInfo);
        } catch (Exception e) {
            Logger.e("Vita.CompResourceVisitHelper", "safeToJson exception", e);
            return com.pushsdk.a.d;
        }
    }

    public static k a() {
        if (w == null) {
            synchronized (k.class) {
                if (w == null) {
                    w = new k();
                }
            }
        }
        return w;
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a z() {
        if (!this.x) {
            return null;
        }
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.j;
        if (aVar != null) {
            return aVar;
        }
        synchronized (k.class) {
            if (this.j == null) {
                this.j = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_manual_comp_offline_index", false, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072yC\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.j;
    }

    public com.xunmeng.pinduoduo.arch.vita.p.a b() {
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        synchronized (k.class) {
            if (this.t == null) {
                this.t = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("comp_resource_used", true, null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072z2\u0005\u0007%s\u0005\u0007%s", "0", "comp_resource_used", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.utils.t.b()));
            }
        }
        return this.t;
    }

    public Pair<Integer, Integer> c(String str) {
        CompDailyUsageStatisticsInfo compDailyUsageStatisticsInfo;
        Map<String, CompDailyUsageStatisticsInfo> map = this.q;
        if (map != null && (compDailyUsageStatisticsInfo = (CompDailyUsageStatisticsInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str)) != null) {
            Logger.logI("Vita.CompResourceVisitHelper", "statistics info key=%s coldCount=%d days=%d lastUsed=%b used=%b", "0", str, Integer.valueOf(compDailyUsageStatisticsInfo.getColdCount()), Integer.valueOf(compDailyUsageStatisticsInfo.getDays()), Boolean.valueOf(compDailyUsageStatisticsInfo.isLastUsed()), Boolean.valueOf(compDailyUsageStatisticsInfo.isUsed()));
            if (!compDailyUsageStatisticsInfo.isLastUsed() && !compDailyUsageStatisticsInfo.isUsed()) {
                return Pair.create(Integer.valueOf(compDailyUsageStatisticsInfo.getColdCount()), Integer.valueOf(compDailyUsageStatisticsInfo.getDays()));
            }
        }
        return Pair.create(-1, 0);
    }

    private k() {
        this.x = false;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        this.y = anonymousClass3;
        this.x = com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("exp_vita_clean_manual_comp_6050", "false"));
        com.xunmeng.pinduoduo.arch.vita.b.a.d().g().j(anonymousClass3);
    }

    private void I(String str, Map<String, Boolean> map, Map<String, Float> map2, Map<String, Long> map3) {
        if (TextUtils.isEmpty(str)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072El", "0");
        } else if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) != 0) {
            int i = 0;
            for (Boolean bool : map.values()) {
                if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    i++;
                }
            }
            float M = i / com.xunmeng.pinduoduo.aop_defensor.l.M(map);
            com.xunmeng.pinduoduo.aop_defensor.l.I(map3, "amount", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.M(map)));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map3, "useCount", Long.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(map2, "validRate", Float.valueOf(M));
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072EB", "0");
        }
    }

    private Pair<Boolean, Long> K(String str) {
        al g = com.xunmeng.pinduoduo.arch.vita.b.a.g();
        if (g == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072F9", "0");
            return new Pair<>(false, 0L);
        }
        LocalComponentInfo d = g.d(str);
        if (d == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Fm", "0");
            return new Pair<>(false, 0L);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Fn\u0005\u0007%s", "0", str);
        HashSet hashSet = new HashSet();
        Set<String> q = g.q(str);
        if (!com.xunmeng.pinduoduo.util.ac.a(q)) {
            hashSet.addAll(q);
        }
        long k = g.k(str, g.j(str));
        boolean B = com.xunmeng.pinduoduo.arch.vita.b.a.m().B(str, "deleteComp");
        if (B && A() != null && z() != null) {
            A().putString(str, d.version).commit();
            com.xunmeng.pinduoduo.arch.vita.p.a A = A();
            A.putString(str + "_buildNo", d.buildNumber).commit();
            com.xunmeng.pinduoduo.arch.vita.p.a A2 = A();
            A2.putFloat(str + "_size", ((float) k) / 1024.0f).commit();
            z().putStringSet(str, hashSet).commit();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.n, str, hashSet);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FI\u0005\u0007%s", "0", str);
        }
        return new Pair<>(Boolean.valueOf(B), Long.valueOf(k));
    }

    private void L() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("CompResourceVisitHelper#reportAutoCleanData", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.l

            /* renamed from: a  reason: collision with root package name */
            private final k f8535a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8535a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8535a = this;
            }
        });
    }

    private void M(String str) {
        if (!TextUtils.isEmpty(str) && A() != null && z() != null) {
            A().remove(str).commit();
            com.xunmeng.pinduoduo.arch.vita.p.a A = A();
            A.remove(str + "_buildNo").commit();
            com.xunmeng.pinduoduo.arch.vita.p.a A2 = A();
            A2.remove(str + "_size").commit();
            this.n.remove(str);
            z().remove(str);
        }
    }

    private void O() {
        boolean z;
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.n()) {
            return;
        }
        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.g().m().getLong("comp_used_report_time", 0L) > 86400000) {
            z = true;
        } else {
            z = false;
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072Gv\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (z) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "CompResourceVisitHelper#reportCompUsedData", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.k.1
                @Override // java.lang.Runnable
                public void run() {
                    String[] b = k.this.b().b();
                    if (b != null && b.length > 0) {
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "eventType", "reportConversionRate");
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yV\u0005\u0007%s", "0", hashMap);
                        com.xunmeng.pinduoduo.arch.vita.utils.m.c("compUsed", hashMap, null, null, null);
                        for (String str : b) {
                            if (TextUtils.isEmpty(str)) {
                                Logger.logW(com.pushsdk.a.d, "\u0005\u00072yW", "0");
                            } else {
                                boolean f = k.this.b().f(str);
                                HashMap hashMap2 = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "eventType", "usedComp");
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "compId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str));
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "exist", Boolean.toString(f));
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072yV\u0005\u0007%s", "0", hashMap2);
                                com.xunmeng.pinduoduo.arch.vita.utils.m.c("compUsed", hashMap2, null, null, null);
                            }
                        }
                        k.this.b().clear().commit();
                        com.xunmeng.pinduoduo.arch.vita.b.a.g().m().putLong("comp_used_report_time", System.currentTimeMillis());
                        return;
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072yv", "0");
                }
            });
        }
    }

    public void d(final String str, final String str2) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.b()) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072FX", "0");
        } else {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "CompResourceVisitHelper#updateVisitData", new Runnable(this, str, str2) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.m

                /* renamed from: a  reason: collision with root package name */
                private final k f8536a;
                private final String b;
                private final String c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f8536a.h(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8536a = this;
                    this.b = str;
                    this.c = str2;
                }
            });
        }
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gf\u0005\u0007%s", "0", str);
        this.o.remove(str);
        C().remove(str).commit();
    }

    public void f(final List<String> list, final String str) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.n()) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "CompResourceVisitHelper#updateUsedCompId", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.k.2
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0050 -> B:21:0x0057). Please submit an issue!!! */
            @Override // java.lang.Runnable
            public void run() {
                if (str != null) {
                    List list2 = list;
                    if (list2 == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list2) <= 1) {
                        try {
                            List list3 = list;
                            if (list3 != null && list3.size() == 1) {
                                k.this.b().putBoolean((String) list.get(0), true).commit();
                            } else if (!k.this.b().contains(str)) {
                                k.this.b().putBoolean(str, false).commit();
                            }
                        } catch (Exception e) {
                            Logger.e("Vita.CompResourceVisitHelper", "updateVisitCompId exception", e);
                        }
                    }
                }
            }
        });
    }

    public Map<String, CompDailyUsageStatisticsInfo> g() {
        String a2 = B().a("comp_daily_usage_statistics");
        if (!TextUtils.isEmpty(a2)) {
            return (Map) com.xunmeng.pinduoduo.arch.vita.utils.o.c(a2, new TypeToken<Map<String, CompDailyUsageStatisticsInfo>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.c_2$5
            }.getType());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(String str, String str2) {
        D();
        if (com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            J();
        }
        List<String> c = com.xunmeng.pinduoduo.arch.vita.af.a().c(str, str2);
        if (c != null && com.xunmeng.pinduoduo.aop_defensor.l.u(c) == 1) {
            String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(c, 0);
            CompResourceVisitInfo compResourceVisitInfo = (CompResourceVisitInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.o, str3);
            if (compResourceVisitInfo == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072H3", "0");
                return;
            }
            compResourceVisitInfo.setVisited(true);
            Map<String, Boolean> resourceVisitInfo = compResourceVisitInfo.getResourceVisitInfo();
            if (str2 != null) {
                String n = com.xunmeng.pinduoduo.arch.vita.utils.z.n(str2);
                if (resourceVisitInfo != null && com.xunmeng.pinduoduo.aop_defensor.l.h(resourceVisitInfo, n) != null && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(resourceVisitInfo, n))) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(resourceVisitInfo, n, true);
                }
            }
            try {
                C().putString(str3, N(compResourceVisitInfo)).commit();
                return;
            } catch (Exception e) {
                Logger.e("Vita.CompResourceVisitHelper", "updateVisitData exception", e);
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072GR\u0005\u0007%s", "0", c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        if (A() == null) {
            return;
        }
        String[] b = A().b();
        long j = 0;
        float f = 0.0f;
        if (b != null && b.length > 0) {
            float f2 = 0.0f;
            for (String str : b) {
                if (!str.endsWith("_buildNo") && !str.endsWith("_size")) {
                    f2 += A().getFloat(str + "_size", 0.0f);
                    j++;
                }
            }
            f = f2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Hs\u0005\u0007%d", "0", Float.valueOf(f));
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("deletableManualComponents", com.xunmeng.pinduoduo.arch.vita.utils.q.a("type", "deleteSum").c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("deleteSize", Float.valueOf(f)).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("amount", Long.valueOf(j)).c());
    }
}
