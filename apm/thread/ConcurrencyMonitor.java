package com.xunmeng.pinduoduo.apm.thread;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.at;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ConcurrencyMonitor {
    private static final Random i = new Random();

    /* renamed from: a  reason: collision with root package name */
    public static int f6711a = 0;
    private static final List<String> j = new ArrayList();
    private static final a k = new a("ReservedIo");
    private static final a l = new a("ReservedCompute");
    private static final a m = new a("ReservedSched");
    public static ScheduledFuture<?> b = null;
    public static final Configs c = new Configs();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum ConcurrencyLevel {
        LOW,
        MODERATE,
        HIGH,
        SEVERE,
        CRITICAL
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final String f6714a;
        final List<ConcurrencyLevel> b = new ArrayList();
        final Map<ThreadBiz, Long> c = new HashMap();
        final Map<String, Long> d = new HashMap();
        final List<at> e = new ArrayList();
        int f = 0;
        int g = 0;
        at h = null;
        Pair<ThreadBiz, Long> i = null;
        Pair<String, Long> j = null;
        String k = null;

        void l() {
            this.b.clear();
            this.c.clear();
            this.d.clear();
            this.h = null;
            this.i = null;
            this.j = null;
            this.f = 0;
            this.g = 0;
        }

        a(String str) {
            this.f6714a = str;
        }
    }

    private static ConcurrencyLevel s(int i2, List<b> list) {
        int i3 = 0;
        for (int i4 = 0; i4 < l.u(list); i4++) {
            if (i2 > i3 && i2 <= ((b) l.y(list, i4)).b) {
                return ((b) l.y(list, i4)).f6715a;
            }
            i3 = ((b) l.y(list, i4)).b;
        }
        return ConcurrencyLevel.LOW;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.thread.ConcurrencyMonitor$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6713a;

        static {
            int[] iArr = new int[ThreadType.values().length];
            f6713a = iArr;
            try {
                iArr[ThreadType.IoThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6713a[ThreadType.ComputeThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6713a[ThreadType.ScheduledThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class Configs {
        int highSampling;
        final List<b> levels;
        int points;
        final Map<String, c> poolConfigs;
        int sampling;

        private Configs() {
            this.levels = new ArrayList();
            this.poolConfigs = new HashMap();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        ConcurrencyLevel f6715a;
        int b;

        b(ConcurrencyLevel concurrencyLevel, int i) {
            this.f6715a = concurrencyLevel;
            this.b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        String f6716a;
        final List<b> b;

        private c() {
            this.b = new ArrayList();
        }
    }

    public static void e() {
        Random random = i;
        Configs configs = c;
        if (random.nextInt(configs.sampling) != 1 && !com.aimi.android.common.build.a.f883a) {
            ThreadPool.getInstance().delayTask(ThreadBiz.HX, "ConcurrencyMonitor#RandomMonitor", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.thread.ConcurrencyMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    ConcurrencyMonitor.e();
                }
            }, 1000 * configs.points);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071VV", "0");
        b = ThreadPool.getInstance().periodTask(ThreadBiz.HX, "ConcurrencyMonitor#Stat", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.thread.ConcurrencyMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                ConcurrencyMonitor.h();
                if (ConcurrencyMonitor.f6711a <= ConcurrencyMonitor.c.points) {
                    ConcurrencyMonitor.f();
                    return;
                }
                ScheduledFuture<?> scheduledFuture = ConcurrencyMonitor.b;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                ConcurrencyMonitor.g();
                ThreadPool.getInstance().delayTask(ThreadBiz.HX, "ConcurrencyMonitor#RandomMonitor", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.thread.ConcurrencyMonitor.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ConcurrencyMonitor.e();
                    }
                }, 1000 * ConcurrencyMonitor.c.points);
            }
        }, 0L, 1000L);
    }

    public static void g() {
        q(k);
        q(l);
        q(m);
        t();
    }

    static /* synthetic */ int h() {
        int i2 = f6711a;
        f6711a = i2 + 1;
        return i2;
    }

    private static List<b> n(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            arrayList.add(new b(ConcurrencyLevel.values()[i2], jSONArray.getInt(i2)));
        }
        return arrayList;
    }

    private static Map<String, c> o(JSONArray jSONArray) throws JSONException {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            c cVar = new c();
            JSONObject jSONObject = jSONArray.getJSONObject(i2);
            cVar.f6716a = jSONObject.getString("name");
            cVar.b.addAll(n(jSONObject.getJSONArray("levels")));
            l.I(hashMap, cVar.f6716a, cVar);
        }
        return hashMap;
    }

    private static void q(a aVar) {
        String str;
        String str2;
        String name;
        String str3;
        long j2;
        long c2;
        long c3;
        Iterator V = l.V(aVar.b);
        int i2 = 0;
        int i3 = 0;
        while (V.hasNext()) {
            ConcurrencyLevel concurrencyLevel = (ConcurrencyLevel) V.next();
            if (concurrencyLevel.compareTo(ConcurrencyLevel.HIGH) >= 0) {
                i2++;
            }
            if (concurrencyLevel.compareTo(ConcurrencyLevel.LOW) == 0) {
                i3++;
            }
        }
        Configs configs = c;
        ConcurrencyLevel s = s(i2, configs.levels);
        ConcurrencyLevel s2 = s(i3, configs.levels);
        if (s.compareTo(ConcurrencyLevel.SEVERE) < 0 && i.nextInt(configs.highSampling) != 1) {
            return;
        }
        Pair pair = null;
        HashMap hashMap = new HashMap();
        Iterator V2 = l.V(j);
        while (V2.hasNext()) {
            String str4 = (String) V2.next();
            int i4 = (Integer) l.h(hashMap, str4);
            if (i4 == null) {
                i4 = 0;
            }
            l.I(hashMap, str4, i4);
            if (pair == null || p.b(i4) > p.b((Integer) pair.second)) {
                pair = Pair.create(str4, i4);
            }
        }
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "name", aVar.f6714a);
        l.I(hashMap2, "level_busy", s.name());
        l.I(hashMap2, "level_idle", s2.name());
        if (!com.aimi.android.common.build.b.v()) {
            str = "0";
        } else {
            str = "1";
        }
        l.I(hashMap2, "startByUser", str);
        HashMap hashMap3 = new HashMap();
        String str5 = "unknown";
        if (aVar.h == null) {
            str2 = "unknown";
        } else {
            str2 = aVar.h.f22811a.name() + "#" + aVar.h.b;
        }
        l.I(hashMap3, "top_stat", str2);
        if (aVar.i == null) {
            name = "unknown";
        } else {
            name = ((ThreadBiz) aVar.i.first).name();
        }
        l.I(hashMap3, "top_biz", name);
        if (aVar.j == null) {
            str3 = "unknown";
        } else {
            str3 = (String) aVar.j.first;
        }
        l.I(hashMap3, "top_task", str3);
        if (pair != null) {
            str5 = (String) pair.first;
        }
        l.I(hashMap3, "top_page", str5);
        if (!TextUtils.isEmpty(aVar.k)) {
            l.I(hashMap3, "exception", aVar.k);
        }
        HashMap hashMap4 = new HashMap();
        l.I(hashMap4, "alive", Long.valueOf(com.aimi.android.common.build.b.h()));
        l.I(hashMap4, "task_count", Long.valueOf(Integer.valueOf(aVar.f).longValue()));
        long j3 = 0;
        if (aVar.h == null) {
            j2 = 0;
        } else {
            j2 = aVar.h.h - aVar.h.g;
        }
        l.I(hashMap4, "top_stat_uptime", Long.valueOf(j2));
        if (aVar.i == null) {
            c2 = 0;
        } else {
            c2 = p.c((Long) aVar.i.second);
        }
        l.I(hashMap4, "top_biz_uptime", Long.valueOf(c2));
        if (aVar.j == null) {
            c3 = 0;
        } else {
            c3 = p.c((Long) aVar.j.second);
        }
        l.I(hashMap4, "top_task_uptime", Long.valueOf(c3));
        if (pair != null) {
            j3 = p.b((Integer) pair.second);
        }
        l.I(hashMap4, "top_page_count", Long.valueOf(j3));
        HashMap hashMap5 = new HashMap();
        l.I(hashMap5, "ave_thread", Float.valueOf((aVar.g * 1.0f) / c.points));
        ITracker.PMMReport().customReport(new c.a().q(70097L).o(hashMap4).p(hashMap5).l(hashMap2).n(hashMap3).v());
        if (com.aimi.android.common.build.a.f883a) {
            Logger.logD("APM.ConcurrencyMonitor", " reported:70097, tags: " + hashMap2 + ", extras: " + hashMap3 + ", longMetrics: " + hashMap4, "0");
        }
    }

    private static ConcurrencyLevel r(int i2, SubThreadBiz subThreadBiz) {
        c cVar;
        if (subThreadBiz == SubThreadBiz.ReservedIo) {
            c cVar2 = (c) l.h(c.poolConfigs, "io");
            if (cVar2 != null) {
                return s(i2, cVar2.b);
            }
        } else if (subThreadBiz == SubThreadBiz.ReservedCompute) {
            c cVar3 = (c) l.h(c.poolConfigs, "compute");
            if (cVar3 != null) {
                return s(i2, cVar3.b);
            }
        } else if (subThreadBiz == SubThreadBiz.ReservedSched && (cVar = (c) l.h(c.poolConfigs, "sched")) != null) {
            return s(i2, cVar.b);
        }
        return ConcurrencyLevel.LOW;
    }

    private static void t() {
        j.clear();
        k.l();
        l.l();
        m.l();
        f6711a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d() {
        if (p()) {
            e();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x015c, code lost:
        if (r9 > (r13.h.h - r13.h.g)) goto L74;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f() {
        /*
            Method dump skipped, instructions count: 741
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.thread.ConcurrencyMonitor.f():void");
    }

    private static boolean p() {
        String configuration = Configuration.getInstance().getConfiguration("apm.threadpool_concurrency_59300", com.pushsdk.a.d);
        Logger.logI("APM.ConcurrencyMonitor", "config =" + configuration, "0");
        try {
            JSONObject jSONObject = new JSONObject(configuration);
            Configs configs = c;
            configs.sampling = jSONObject.optInt("sampling", 100);
            configs.points = jSONObject.optInt("points", 30);
            configs.highSampling = jSONObject.optInt("highSampling", 100);
            configs.poolConfigs.putAll(o(jSONObject.getJSONArray("pools")));
            configs.levels.addAll(n(jSONObject.getJSONArray("levels")));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
