package com.xunmeng.pinduoduo.arch.vita.p;

import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.f;
import com.xunmeng.pinduoduo.arch.vita.utils.t;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.vita.patch.b.d;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f8583a = 0;
        public long b = 0;
        public long c = 0;
    }

    public static float c(float f) {
        return new BigDecimal(f).setScale(2, 4).floatValue();
    }

    private void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072E2", "0");
        k.a k = com.xunmeng.pinduoduo.arch.vita.b.a.k();
        List<LocalComponentInfo> v = com.xunmeng.pinduoduo.arch.vita.b.a.m().v();
        if (v == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        Iterator V = l.V(v);
        while (V.hasNext()) {
            LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
            long max = Math.max(0L, com.xunmeng.pinduoduo.arch.vita.b.a.g().k(localComponentInfo.uniqueName, com.xunmeng.pinduoduo.arch.vita.b.a.g().j(localComponentInfo.uniqueName)));
            if (hashMap.containsKey(localComponentInfo.mcmGroupEnName)) {
                l.I(hashMap, localComponentInfo.mcmGroupEnName, new Pair(Long.valueOf(p.c((Long) ((Pair) l.h(hashMap, localComponentInfo.mcmGroupEnName)).first) + max), Long.valueOf(p.c((Long) ((Pair) l.h(hashMap, localComponentInfo.mcmGroupEnName)).second) + 1)));
            } else {
                l.I(hashMap, localComponentInfo.mcmGroupEnName, new Pair(Long.valueOf(max), 1L));
            }
            h(k, localComponentInfo.uniqueName, localComponentInfo.mcmGroupEnName, max);
        }
        i(k, hashMap);
    }

    private void f(k.a aVar, String str, String str2, String str3, long j, long j2, boolean z) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        HashMap hashMap4 = new HashMap();
        l.K(hashMap, "type", str3);
        l.K(hashMap, "componentName", f.a(str));
        l.K(hashMap, "isUsedFileSeparatePatch", String.valueOf(z));
        if (d.a(str3, "prefixMatchSum")) {
            l.K(hashMap4, "amount", Long.valueOf(j2));
        } else {
            l.K(hashMap2, "version", str2);
        }
        l.K(hashMap3, "size", Float.valueOf(((float) j) / 1024.0f));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072DI\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j2), Long.valueOf(j));
        aVar.a("component_disk_size", hashMap, hashMap2, hashMap3, hashMap4);
    }

    private void g(k.a aVar, a aVar2, long j) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.K(hashMap, "type", "comp_disk_size_v2");
        l.K(hashMap, "dirName", "total");
        l.K(hashMap2, "incDirSize", Float.valueOf(c(((float) aVar2.b) / 1024.0f)));
        l.K(hashMap2, "emptyDirSize", Float.valueOf(c(((float) aVar2.c) / 1024.0f)));
        l.K(hashMap2, "size", Float.valueOf(c(((float) aVar2.f8583a) / 1024.0f)));
        l.K(hashMap3, "amount", Long.valueOf(j));
        aVar.a("component_disk_size", hashMap, null, hashMap2, hashMap3);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ED\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Long.valueOf(aVar2.f8583a), Long.valueOf(aVar2.b), Long.valueOf(aVar2.c));
    }

    private void h(k.a aVar, String str, String str2, long j) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.K(hashMap, "compId", f.a(str));
        l.K(hashMap, "mcmGroup", str2);
        l.K(hashMap2, "diskSize", Float.valueOf(((float) j) / 1024.0f));
        aVar.a("compid_size", hashMap, null, hashMap2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0149  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 614
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.p.b.b():void");
    }

    private void i(k.a aVar, Map<String, Pair<Long, Long>> map) {
        String key;
        if (map.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Pair<Long, Long>> entry : map.entrySet()) {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            if (d.b(entry.getKey())) {
                key = "unknown";
            } else {
                key = entry.getKey();
            }
            l.K(hashMap, "mcmGroup", key);
            l.K(hashMap2, "diskSize", Float.valueOf(((float) p.c((Long) entry.getValue().first)) / 1024.0f));
            l.K(hashMap3, "compCount", (Long) entry.getValue().second);
            aVar.a("mcm_group_size", hashMap, null, hashMap2, hashMap3);
        }
    }

    public void a() {
        boolean z;
        if (t.a()) {
            if (System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.g().m().getLong("disk_space_monitor_last_report_time", 0L) > 86400000) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ThreadPool.getInstance().delayTask(ThreadBiz.BS, "DiskSpaceMonitor#reportDiskSpace", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.p.c

                    /* renamed from: a  reason: collision with root package name */
                    private final b f8584a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8584a.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8584a = this;
                    }
                }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d() {
        b();
        e();
        com.xunmeng.pinduoduo.arch.vita.b.a.g().m().putLong("disk_space_monitor_last_report_time", System.currentTimeMillis()).commit();
    }
}
