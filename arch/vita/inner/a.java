package com.xunmeng.pinduoduo.arch.vita.inner;

import android.util.Pair;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback;
import com.xunmeng.basiccomponent.irisinterface.downloader.c;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.client.OfflineIndexComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a implements com.xunmeng.pinduoduo.arch.vita.fs.e.a {
    private static final a x = new a();
    private final String s = "component.auto_comp_clean_config";
    private final String t = "_buildNo";
    private final String u = "_size";
    private final String v = "_index.json";
    private final String w = "auto_clean_update_size_5940";
    private final Map<String, Set<String>> y = new ConcurrentHashMap();
    private final Set<String> z = Collections.synchronizedSet(new HashSet());
    private int A = 15;
    private int B = 100;
    private final List<String> C = new ArrayList();
    private final List<String> D = new ArrayList();
    private int E = 3;
    private final com.xunmeng.pinduoduo.arch.vita.p.a p = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_comp_offline_index", false, null);
    private final com.xunmeng.pinduoduo.arch.vita.p.a q = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_comp_offline_visit_count", false, null);
    private final com.xunmeng.pinduoduo.arch.vita.p.a r = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita_comp_offline_comp_info_index", false, null);

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.e.a
    public List<com.xunmeng.pinduoduo.arch.vita.fs.e.b> a() {
        ArrayList arrayList = new ArrayList();
        String[] b = this.r.b();
        if (b != null) {
            for (String str : b) {
                if (!str.endsWith("_buildNo") && !str.endsWith("_size")) {
                    arrayList.add(new com.xunmeng.pinduoduo.arch.vita.fs.e.b(str, this.r.getString(str, "0.0.0"), this.r.getString(str + "_buildNo", null)));
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.e.a
    public com.xunmeng.pinduoduo.arch.vita.fs.e.b b(String str) {
        if (!this.r.contains(str)) {
            return null;
        }
        String string = this.r.getString(str, "0.0.0");
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.r;
        return new com.xunmeng.pinduoduo.arch.vita.fs.e.b(str, string, aVar.getString(str + "_buildNo", null));
    }

    public Pair<Boolean, Long> g(String str, String str2) {
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str);
        if (d == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072xW", "0");
            return new Pair<>(false, 0L);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yq\u0005\u0007%s", "0", str);
        HashSet hashSet = new HashSet();
        Set<String> q = com.xunmeng.pinduoduo.arch.vita.b.a.g().q(str);
        if (!com.xunmeng.pinduoduo.util.ac.a(q)) {
            hashSet.addAll(q);
        }
        long k = com.xunmeng.pinduoduo.arch.vita.b.a.g().k(str, com.xunmeng.pinduoduo.arch.vita.b.a.g().j(str));
        String str7 = "version";
        if (!com.xunmeng.pinduoduo.vita.patch.b.d.a(str2, "deleteAuto")) {
            str3 = "deviceOptExpValue";
            str4 = com.pushsdk.a.d;
            str5 = "\u0005\u00072yy\u0005\u0007%s";
            str6 = "autoClean";
        } else if (!AbTest.instance().isFlowControl("ab_vita_delete_auto_5890", false)) {
            this.r.putString(str, d.version).commit();
            this.r.putString(str + "_buildNo", d.buildNumber).commit();
            float f = ((float) k) / 1024.0f;
            this.r.putFloat(str + "_size", f).commit();
            this.p.putStringSet(str, hashSet).commit();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.y, str, hashSet);
            z = com.xunmeng.pinduoduo.arch.vita.b.a.m().A(str);
            com.xunmeng.pinduoduo.arch.vita.utils.m.c("autoClean", com.xunmeng.pinduoduo.arch.vita.utils.q.a("type", "deleteAuto").b("componentId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str)).b("deviceOptExpValue", com.xunmeng.pinduoduo.arch.vita.utils.e.f("ab_storage_low_system_device_opt", "0")).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("version", d.version).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("deleteSize", Float.valueOf(f)).c(), null);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072yy\u0005\u0007%s", "0", str);
            return new Pair<>(Boolean.valueOf(z), Long.valueOf(k));
        } else {
            str4 = com.pushsdk.a.d;
            str5 = "\u0005\u00072yy\u0005\u0007%s";
            str6 = "autoClean";
            str7 = "version";
            str3 = "deviceOptExpValue";
        }
        boolean A = com.xunmeng.pinduoduo.arch.vita.b.a.m().A(str);
        if (A) {
            this.r.putString(str, d.version).commit();
            this.r.putString(str + "_buildNo", d.buildNumber).commit();
            float f2 = ((float) k) / 1024.0f;
            this.r.putFloat(str + "_size", f2).commit();
            this.p.putStringSet(str, hashSet).commit();
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.y, str, hashSet);
            com.xunmeng.pinduoduo.arch.vita.utils.m.c(str6, com.xunmeng.pinduoduo.arch.vita.utils.q.a("type", "deleteAuto").b("componentId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str)).b(str3, com.xunmeng.pinduoduo.arch.vita.utils.e.f("ab_storage_low_system_device_opt", "0")).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a(str7, d.version).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("deleteSize", Float.valueOf(f2)).c(), null);
            Logger.logI(str4, str5, "0", str);
        }
        z = A;
        return new Pair<>(Boolean.valueOf(z), Long.valueOf(k));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j() {
        String[] b = this.r.b();
        float f = 0.0f;
        long j = 0;
        if (b != null && b.length > 0) {
            H(b);
            float f2 = 0.0f;
            for (String str : b) {
                if (!str.endsWith("_buildNo") && !str.endsWith("_size")) {
                    f2 += this.r.getFloat(str + "_size", 0.0f);
                    j++;
                }
            }
            f = f2;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072yZ\u0005\u0007%f", "0", Float.valueOf(f));
        com.xunmeng.pinduoduo.arch.vita.utils.m.c("autoClean", com.xunmeng.pinduoduo.arch.vita.utils.q.a("type", "deleteSum").b("deviceOptExpValue", com.xunmeng.pinduoduo.arch.vita.utils.e.f("ab_storage_low_system_device_opt", "0")).c(), null, com.xunmeng.pinduoduo.arch.vita.utils.q.a("deleteSize", Float.valueOf(f)).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("amount", Long.valueOf(j)).c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(String str, Set set, String str2, String str3) {
        this.y.remove(str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.y, str, set);
        this.r.putString(str, str2).commit();
        com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.r;
        aVar.putString(str + "_buildNo", str3).commit();
        this.p.putStringSet(str, set).commit();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072A1\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, str2, Integer.valueOf(set.size()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(final OfflineIndexComponentInfo offlineIndexComponentInfo) {
        c.a aVar = new c.a();
        if (AbTest.instance().isFlowControl("ab_vita_auto_download_business_5980", true)) {
            aVar.w(offlineIndexComponentInfo.getIndexUrl()).A("vita_download_channel");
        } else {
            aVar.w(offlineIndexComponentInfo.getIndexUrl());
        }
        com.xunmeng.basiccomponent.irisinterface.downloader.a<com.xunmeng.basiccomponent.irisinterface.downloader.d> c = com.xunmeng.basiccomponent.irisinterface.downloader.f.a().c(aVar.T());
        if (c != null) {
            c.a(new DownloadCallback<com.xunmeng.basiccomponent.irisinterface.downloader.d>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.a.1
                /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0203 A[Catch: IOException -> 0x0207, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x0207, blocks: (B:55:0x01c0, B:71:0x0203), top: B:90:0x0009 }] */
                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                /* renamed from: c */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d r17) {
                    /*
                        Method dump skipped, instructions count: 547
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.inner.a.AnonymousClass1.onCompleted(com.xunmeng.basiccomponent.irisinterface.downloader.d):void");
                }

                @Override // com.xunmeng.basiccomponent.irisinterface.downloader.DownloadCallback
                public void onProgress(long j, long j2) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(String str) {
        String[] b = this.p.b();
        if (b != null && b.length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : b) {
                if (!this.y.containsKey(str2)) {
                    Set<String> c = this.p.c(str2);
                    if (c == null) {
                        c = new HashSet<>();
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.y, str2, c);
                }
                Set set = (Set) com.xunmeng.pinduoduo.aop_defensor.l.h(this.y, str2);
                if (set != null && set.contains(str)) {
                    arrayList.add(str2);
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ab\u0005\u0007%s", "0", str);
                return;
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) == 1) {
                String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, 0);
                if (this.z.contains(str3)) {
                    return;
                }
                int i = this.q.getInt(str3, 0) + 1;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ac\u0005\u0007%s\u0005\u0007%d", "0", str3, Integer.valueOf(i));
                int i2 = this.E;
                if (i >= i2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072AB\u0005\u0007%s\u0005\u0007%d", "0", str3, Integer.valueOf(i2));
                    String string = this.r.getString(str3, com.pushsdk.a.d);
                    F(str3);
                    com.xunmeng.pinduoduo.arch.vita.utils.m.c("autoClean", com.xunmeng.pinduoduo.arch.vita.utils.q.a("type", "recoveryDownload").b("componentId", com.xunmeng.pinduoduo.arch.vita.utils.f.a(str3)).b("deviceOptExpValue", com.xunmeng.pinduoduo.arch.vita.utils.e.f("ab_storage_low_system_device_opt", "0")).c(), com.xunmeng.pinduoduo.arch.vita.utils.q.a("version", string).c(), null, null);
                    return;
                }
                this.q.putInt(str3, i).commit();
                this.z.add(str3);
                return;
            } else {
                return;
            }
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072A2", "0");
    }

    private a() {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#AutoDownloadCompHelper", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.b

            /* renamed from: a  reason: collision with root package name */
            private final a f8521a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8521a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8521a = this;
            }
        });
    }

    private void F(String str) {
        if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(str) && com.xunmeng.pinduoduo.arch.vita.utils.a.d()) {
            this.q.remove(str).commit();
            this.r.remove(str).commit();
            com.xunmeng.pinduoduo.arch.vita.p.a aVar = this.r;
            aVar.remove(str + "_buildNo").commit();
            com.xunmeng.pinduoduo.arch.vita.p.a aVar2 = this.r;
            aVar2.remove(str + "_size").commit();
            this.y.remove(str);
        }
    }

    private boolean G(String str) {
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str)) {
            return false;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.o().d(str);
    }

    private void H(String[] strArr) {
        if (!AbTest.instance().isFlowControl("ab_vita_auto_clean_update_size_5910", true)) {
            return;
        }
        if (this.r.getBoolean("auto_clean_update_size_5940", false)) {
            return;
        }
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        String str = com.pushsdk.a.d;
        if (h != null) {
            str = h.b("component.auto_clean_update_size", com.pushsdk.a.d);
        }
        Map map = (Map) com.xunmeng.pinduoduo.arch.vita.utils.o.c(str, new TypeToken<Map<String, Float>>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.AutoDownloadCompHelper$2
        }.getType());
        if (map != null && !map.isEmpty()) {
            for (String str2 : strArr) {
                float f = this.r.getFloat(str2 + "_size", 0.0f);
                if (map.containsKey(str2) && com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2) != null && f > com.xunmeng.pinduoduo.aop_defensor.p.d((Float) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2)) * 10.0f) {
                    this.r.putFloat(str2 + "_size", f / 1024.0f).commit();
                }
            }
            this.r.putBoolean("auto_clean_update_size_5940", true).commit();
        }
    }

    public void d(final String str) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.d() || com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || !com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#updateVisit", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.c

            /* renamed from: a  reason: collision with root package name */
            private final a f8522a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8522a.n(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8522a = this;
                this.b = str;
            }
        });
    }

    public void e(final OfflineIndexComponentInfo offlineIndexComponentInfo) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.d() || com.xunmeng.pinduoduo.vita.patch.b.d.b(offlineIndexComponentInfo.getUniqueName()) || com.xunmeng.pinduoduo.vita.patch.b.d.b(offlineIndexComponentInfo.getIndexUrl()) || !com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#updateIndex", new Runnable(this, offlineIndexComponentInfo) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.d

            /* renamed from: a  reason: collision with root package name */
            private final a f8526a;
            private final OfflineIndexComponentInfo b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8526a.m(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8526a = this;
                this.b = offlineIndexComponentInfo;
            }
        });
    }

    public void f(final String str, final String str2, final String str3, final Set<String> set) {
        if (!com.xunmeng.pinduoduo.arch.vita.utils.a.d()) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#updateIndex2", new Runnable(this, str, set, str2, str3) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.e

            /* renamed from: a  reason: collision with root package name */
            private final a f8527a;
            private final String b;
            private final Set c;
            private final String d;
            private final String e;

            @Override // java.lang.Runnable
            public void run() {
                this.f8527a.l(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8527a = this;
                this.b = str;
                this.c = set;
                this.d = str2;
                this.e = str3;
            }
        });
    }

    public void h(final String str) {
        if (com.xunmeng.pinduoduo.vita.patch.b.d.b(str) || !com.xunmeng.pinduoduo.arch.vita.utils.a.d() || !com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            return;
        }
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#execClean", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.f

            /* renamed from: a  reason: collision with root package name */
            private final a f8528a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8528a.k(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8528a = this;
                this.b = str;
            }
        });
    }

    public void i() {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.BS).post("AutoDownloadCompHelper#reportAutoCleanData", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.g

            /* renamed from: a  reason: collision with root package name */
            private final a f8529a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8529a.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8529a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(String str) {
        boolean z;
        boolean z2;
        LocalComponentInfo d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str);
        if (d != null && d.upgradeType == 1 && !G(str)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.C);
            while (true) {
                if (V.hasNext()) {
                    String str2 = (String) V.next();
                    if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(str2) && str.startsWith(str2)) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zn\u0005\u0007%s", "0", str);
                return;
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.D);
            while (true) {
                if (V2.hasNext()) {
                    String str3 = (String) V2.next();
                    if (!com.xunmeng.pinduoduo.vita.patch.b.d.b(str3) && str.startsWith(str3)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            if (z2) {
                Pair<Integer, Integer> c = k.a().c(str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072zz\u0005\u0007%s\u0005\u0007%d\u0005\u0007%d", "0", str, c.first, c.second);
                if (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) c.first) >= this.B && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) c.second) >= this.A) {
                    g(str, "deleteAuto");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        LocalComponentInfo d;
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        String str = "{}";
        if (h != null) {
            str = h.b("component.auto_comp_clean_config", "{}");
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.A = jSONObject.optInt("cleanMonitorDays", this.A);
            this.B = jSONObject.optInt("cleanMonitorCount", this.B);
            JSONArray optJSONArray = jSONObject.optJSONArray("compPrefixWhiteList");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    this.C.add(optJSONArray.getString(i));
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("cleanCompPrefixList");
            if (optJSONArray2 != null) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    this.D.add(optJSONArray2.getString(i2));
                }
            }
            this.E = jSONObject.optInt("recoveryCount", this.E);
        } catch (Exception e) {
            Logger.e("Vita.AutoDownloadCompHelper", "parse config error", e);
        }
        String[] b = this.r.b();
        if (b != null) {
            for (String str2 : b) {
                if (!str2.endsWith("_buildNo") && !str2.endsWith("_size") && (d = com.xunmeng.pinduoduo.arch.vita.b.a.g().d(str2)) != null && (d.upgradeType != 1 || G(str2))) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072AI\u0005\u0007%s", "0", str2);
                    F(str2);
                }
            }
        }
    }

    public static a c() {
        return x;
    }
}
