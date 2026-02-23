package com.xunmeng.pinduoduo.dynamic_so;

import android.os.Looper;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.w;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements w.a {
    private String f = null;
    private Set<String> g = new HashSet();

    private void i(final String str, final long j, final boolean z, final boolean z2, final long j2, final long j3, final String str2) {
        HandlerBuilder.shareHandler(ThreadBiz.Tool).postDelayed("DynamicSOImpl#reprotImpl", new Runnable(this, str, j, j2, j3, z, z2, str2) { // from class: com.xunmeng.pinduoduo.dynamic_so.c

            /* renamed from: a  reason: collision with root package name */
            private final a f14351a;
            private final String b;
            private final long c;
            private final long d;
            private final long e;
            private final boolean f;
            private final boolean g;
            private final String h;

            @Override // java.lang.Runnable
            public void run() {
                this.f14351a.d(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14351a = this;
                this.b = str;
                this.c = j;
                this.d = j2;
                this.e = j3;
                this.f = z;
                this.g = z2;
                this.h = str2;
            }
        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
    }

    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void a(List<String> list, final w.b bVar, String str, boolean z) {
        d.j(list, new d.a() { // from class: com.xunmeng.pinduoduo.dynamic_so.a.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str2, String str3) {
                bVar.onFailed(str2, str3);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z2, List<String> list2) {
                bVar.onLocalSoCheckEnd(z2, list2);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str2) {
                bVar.onReady(str2);
            }
        }, str, z);
    }

    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void c(final List<String> list, final long j) throws Throwable {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (String str : list) {
            if (!z) {
                sb.append("_");
            }
            sb.append(str);
            z = false;
        }
        final CopyOnWriteArraySet<String> copyOnWriteArraySet = new CopyOnWriteArraySet(list);
        final boolean h = h(copyOnWriteArraySet);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073iI\u0005\u0007%s\u0005\u0007%s", "0", sb, Boolean.valueOf(h));
        if (h) {
            countDownLatch.countDown();
            copyOnWriteArraySet.clear();
        }
        final HashMap hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        ThreadPool.getInstance().computeTask(ThreadBiz.Tool, "DynamicSOImpl#syncLoadso", new Runnable(this, list, h, copyOnWriteArraySet, countDownLatch, hashMap, j) { // from class: com.xunmeng.pinduoduo.dynamic_so.b

            /* renamed from: a  reason: collision with root package name */
            private final a f14350a;
            private final List b;
            private final boolean c;
            private final Set d;
            private final CountDownLatch e;
            private final Map f;
            private final long g;

            @Override // java.lang.Runnable
            public void run() {
                this.f14350a.e(this.b, this.c, this.d, this.e, this.f, this.g);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14350a = this;
                this.b = list;
                this.c = h;
                this.d = copyOnWriteArraySet;
                this.e = countDownLatch;
                this.f = hashMap;
                this.g = j;
            }
        });
        try {
            countDownLatch.await(j, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073jg\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(currentTimeMillis2), Integer.valueOf(copyOnWriteArraySet.size()), Integer.valueOf(hashMap.size()));
        if ((h(copyOnWriteArraySet) || copyOnWriteArraySet.isEmpty()) && hashMap.isEmpty()) {
            i(sb.toString(), currentTimeMillis2, true, h, copyOnWriteArraySet.size(), hashMap.size(), null);
            for (String str2 : list) {
                com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), str2);
            }
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if (!copyOnWriteArraySet.isEmpty()) {
            sb2.append("not callback:");
            for (String str3 : copyOnWriteArraySet) {
                sb2.append(str3);
                sb2.append(":");
            }
            sb2.append("; ");
        }
        if (!hashMap.isEmpty()) {
            sb2.append("err: ");
            for (String str4 : hashMap.keySet()) {
                sb2.append(str4);
                sb2.append(":");
                sb2.append((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, str4));
                sb2.append(";");
            }
        }
        String sb3 = sb2.toString();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073jK\u0005\u0007%s", "0", sb3);
        i(sb.toString(), currentTimeMillis2, false, false, copyOnWriteArraySet.size(), hashMap.size(), sb3);
        throw new Exception(sb3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, long j, long j2, long j3, boolean z, boolean z2, String str2) {
        if (this.f == null) {
            this.f = com.xunmeng.pinduoduo.util.s.a(NewBaseApplication.getContext());
        }
        boolean z3 = false;
        if (!this.g.contains(str)) {
            this.g.add(str);
            z3 = true;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "wait_time", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "left_size", Long.valueOf(j2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "failed_size", Long.valueOf(j3));
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "lib_key", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "first_report", com.pushsdk.a.d + z3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "result", com.pushsdk.a.d + z);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "first_all_ready", com.pushsdk.a.d + z2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "process_name", this.f);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "main_thread", com.pushsdk.a.d + j());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "is_process_start_by_user", com.pushsdk.a.d + com.aimi.android.common.build.b.v());
        HashMap hashMap3 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "err_info", str2);
        ITracker.PMMReport().customReport(new c.a().q(90500L).l(hashMap2).n(hashMap3).o(hashMap).v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(List list, final boolean z, final Set set, final CountDownLatch countDownLatch, final Map map, long j) {
        d.l(list, new d.a() { // from class: com.xunmeng.pinduoduo.dynamic_so.a.2
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                if (z) {
                    return;
                }
                set.remove(str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, str2);
                if (set.isEmpty()) {
                    countDownLatch.countDown();
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                if (z) {
                    return;
                }
                set.remove(str);
                if (set.isEmpty()) {
                    countDownLatch.countDown();
                }
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z2, List list2) {
                v.a(this, z2, list2);
            }
        }, null, true, true, j);
    }

    private boolean h(Set<String> set) {
        for (String str : set) {
            if (!com.aimi.android.common.util.k.r(NewBaseApplication.getContext(), str)) {
                return false;
            }
        }
        return true;
    }

    private boolean j() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.dynamic_so.w.a
    public void b(String str) throws Throwable {
        com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), str);
    }
}
