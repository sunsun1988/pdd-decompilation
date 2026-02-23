package com.xunmeng.pinduoduo.arch.config.internal.ab;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.android.efix.d;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.b.a_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.b_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.c_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.j_0;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.config.internal.util.UpdateToDate;
import com.xunmeng.pinduoduo.arch.config.internal.util.f;
import com.xunmeng.pinduoduo.arch.config.internal.util.g;
import com.xunmeng.pinduoduo.arch.config.internal.util.h;
import com.xunmeng.pinduoduo.arch.config.internal.util.l;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.Environment;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ABWorker {
    private static com.xunmeng.pinduoduo.arch.config.internal.a.a t = com.xunmeng.pinduoduo.arch.config.internal.a.a.f8164a;

    /* renamed from: a  reason: collision with root package name */
    public final c.a f8168a;
    public volatile long d;
    public final l c = new l();
    private final Environment s = com.xunmeng.pinduoduo.arch.foundation.c.c().h();
    public g e = new g("ab_update_lock");
    public final e<String> b = com.xunmeng.pinduoduo.arch.config.internal.util.e.f8241a;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    class ABTask extends AtomicReference<Object> implements l.a, Runnable {
        public static com.android.efix.a efixTag;
        private long compareVer;
        private boolean immediate;
        private boolean isFromTitan;
        private String perceiveType;
        private final long startMillis;
        private long toSleep;
        private final String uid;

        private long getDelayTime(String str) {
            com.android.efix.e c = d.c(new Object[]{str}, this, efixTag, false, 4148);
            if (c.f1422a) {
                return ((Long) c.b).longValue();
            }
            return com.xunmeng.pinduoduo.arch.config.internal.d.b().j(str, 0L);
        }

        private void saveDelayTime(long j, long j2) {
            if (d.c(new Object[]{new Long(j), new Long(j2)}, this, efixTag, false, 4147).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.arch.config.internal.d.b().i("ab_last_delay_time", j);
            com.xunmeng.pinduoduo.arch.config.internal.d.b().i("ab_last_set_time_millis", j2);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.internal.util.l.a
        public boolean cancel(l.a aVar) {
            com.android.efix.e c = d.c(new Object[]{aVar}, this, efixTag, false, 4149);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            ABTask aBTask = (ABTask) aVar;
            if (aBTask != null && com.xunmeng.pinduoduo.arch.foundation.b.e.c(aBTask.uid, this.uid) && (!aBTask.immediate || this.immediate)) {
                return false;
            }
            Object andSet = getAndSet(null);
            if (andSet instanceof ScheduledFuture) {
                ((ScheduledFuture) andSet).cancel(false);
            } else if (andSet instanceof QuickCall) {
                ((QuickCall) andSet).A();
            }
            if (aBTask != null) {
                aBTask.combine(this);
            }
            ABWorker.this.e.c();
            return true;
        }

        ABTask(long j, String str, boolean z, boolean z2, String str2) {
            super(ABTask.class);
            this.uid = str;
            this.immediate = !z;
            this.startMillis = SystemClock.elapsedRealtime();
            this.compareVer = j;
            this.isFromTitan = z2;
            this.perceiveType = str2;
            if (!this.immediate) {
                setNewDelayTime();
            } else {
                this.toSleep = 0L;
            }
        }

        private void setNewDelayTime() {
            long c;
            long c2;
            long c3;
            if (d.c(new Object[0], this, efixTag, false, 4145).f1422a) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean v = com.xunmeng.pinduoduo.arch.config.e.a.v();
            if (!v) {
                long delayTime = getDelayTime("ab_last_delay_time");
                long delayTime2 = getDelayTime("ab_last_set_time_millis");
                Logger.logI("PinRC.ABWorker", "lastDelayTime is " + delayTime + ", lastSetTimeMillis is " + delayTime2, "0");
                long j = currentTimeMillis - delayTime2;
                if (j < 0) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072mX", "0");
                    this.toSleep = 0L;
                    return;
                } else if (j < delayTime) {
                    this.toSleep = delayTime - j;
                    Logger.logI("PinRC.ABWorker", "setDelayTime toSleep: " + this.toSleep, "0");
                    return;
                }
            }
            String a2 = f.a().a("config.gateway_update_ab_delay_max_time", "{\"mainProcessDelayTime\":300000,\"subProcessRandomDelayTime\":1800000,\"subProcessFixedDelayTime\":600000}");
            if (TextUtils.isEmpty(a2)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072n3", "0");
                this.toSleep = (long) (Math.random() * 1800000.0d);
                Logger.logI("PinRC.ABWorker", "setDelayTime toSleep: " + this.toSleep + " process: " + com.xunmeng.pinduoduo.arch.config.internal.util.c.c(), "0");
                return;
            }
            Map map = (Map) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(a2, new TypeToken<Map<String, Long>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.ABWorker.ABTask.1
            }.getType());
            Logger.logI("PinRC.ABWorker", "setDelayTime  delayTimeWayMap: " + map, "0");
            if (map == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072np", "0");
                this.toSleep = (long) (Math.random() * 1800000.0d);
                Logger.logI("PinRC.ABWorker", "setDelayTime toSleep: " + this.toSleep + " process: " + com.xunmeng.pinduoduo.arch.config.internal.util.c.c(), "0");
                return;
            }
            long j2 = 1800000;
            if (v) {
                Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "mainProcessDelayTime");
                if (l == null) {
                    c3 = 1800000;
                } else {
                    c3 = p.c(l);
                }
                if (c3 > 0) {
                    j2 = c3;
                }
                double random = Math.random();
                double d = j2;
                Double.isNaN(d);
                this.toSleep = (long) (random * d);
            } else {
                Long l2 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "subProcessRandomDelayTime");
                Long l3 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "subProcessFixedDelayTime");
                if (l2 == null) {
                    c = 1800000;
                } else {
                    c = p.c(l2);
                }
                long j3 = Consts.UPLOAD_TIME_OUT;
                if (l3 == null) {
                    c2 = 600000;
                } else {
                    c2 = p.c(l3);
                }
                if (c > 0) {
                    j2 = c;
                }
                if (c2 > 0) {
                    j3 = c2;
                }
                double random2 = Math.random();
                double d2 = j2;
                Double.isNaN(d2);
                long j4 = ((long) (random2 * d2)) + j3;
                this.toSleep = j4;
                saveDelayTime(j4, currentTimeMillis);
            }
            Logger.logI("PinRC.ABWorker", "setDelayTime toSleep: " + this.toSleep + " process: " + com.xunmeng.pinduoduo.arch.config.internal.util.c.c(), "0");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v25, types: [java.util.Set] */
        public void setResultOp(a aVar, long j, long j2, long j3, long j4) {
            Gson gson;
            HashMap hashMap;
            HashMap hashMap2;
            HashSet hashSet;
            Type type;
            boolean z;
            if (d.c(new Object[]{aVar, new Long(j), new Long(j2), new Long(j3), new Long(j4)}, this, efixTag, false, 4155).f1422a) {
                return;
            }
            long i = ABWorker.i();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (aVar.b < i) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072nV", "0");
                ABWorker.this.q(i, aVar.b, "local version is larger");
                return;
            }
            HashSet hashSet2 = new HashSet();
            if (aVar.f8172a == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nW", "0");
                return;
            }
            try {
                gson = com.xunmeng.pinduoduo.arch.foundation.c.c().g().a(null).get();
                hashMap = new HashMap(aVar.f8172a.size());
                hashMap2 = new HashMap();
                hashSet = new HashSet();
                type = new TypeToken<com.xunmeng.pinduoduo.arch.config.internal.ab.a>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.ABWorker.ABTask.3
                }.getType();
                Logger.logW("PinRC.ABWorker", "digest: " + aVar.d, "0");
            } catch (Exception e) {
                Logger.e("PinRC.ABWorker", "setResult exception", e);
            }
            if (TextUtils.isEmpty(aVar.d)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072o7", "0");
                ABWorker.this.q(i, aVar.b, "setResult invalid digest");
            } else if (aVar.c != 0 && aVar.c != 1) {
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("type_invalid", true);
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072o8", "0");
                ABWorker.this.q(i, aVar.b, "setResult invalid type");
            } else {
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("type_invalid", false);
                boolean p = ABWorker.this.p();
                Iterator<com.xunmeng.pinduoduo.arch.config.internal.ab.a> it = aVar.f8172a.iterator();
                while (it.hasNext()) {
                    com.xunmeng.pinduoduo.arch.config.internal.ab.a next = it.next();
                    if (next != null) {
                        Iterator<com.xunmeng.pinduoduo.arch.config.internal.ab.a> it2 = it;
                        if (!TextUtils.isEmpty(next.f8173a)) {
                            hashMap2.put(next.f8173a, next.toString());
                            if (aVar.c == 1 && next.e == 1) {
                                hashSet.add(next.f8173a);
                            } else {
                                hashMap.put(next.f8173a, gson.toJson(next, type));
                            }
                            if (p && (aVar.c == 1 || ABWorker.this.o(next))) {
                                hashSet2.add(next.f8173a);
                            }
                        }
                        it = it2;
                    }
                }
                b d = ABWorker.this.f8168a.d();
                if (aVar.c == 1) {
                    z = true;
                } else {
                    z = false;
                }
                Pair<e<j>, Set<String>> B = d.B(true, hashMap, hashSet, z, String.valueOf(aVar.b));
                if (!p) {
                    hashSet2 = (Set) B.second;
                }
                com.xunmeng.pinduoduo.arch.config.e.a.y("PinRC.ABWorker", hashMap2, String.valueOf(aVar.b));
                Logger.logW("PinRC.ABWorker", "mmkv: " + B.first, "0");
                if (aVar.b > ABWorker.this.d) {
                    ABWorker.this.d = aVar.b;
                    ABWorker.this.r(ABWorker.i(), aVar.b);
                }
                com.xunmeng.pinduoduo.arch.config.internal.d.b().e("abworker_data_uid", this.uid);
                com.xunmeng.pinduoduo.arch.config.internal.d.b().e("abworker_ab_header_ver", Long.toString(aVar.b));
                ABWorker.this.l(Long.toString(aVar.b));
                com.xunmeng.pinduoduo.arch.config.internal.d.b().e("ab_digest", aVar.d);
                ABWorker.this.f8168a.e().a(com.xunmeng.pinduoduo.arch.config.e.a.H(), Boolean.TRUE.toString());
                UpdateToDate.a("ab").d(true);
                ABWorker.this.f8168a.f().c(new j_0(String.valueOf(aVar.b), 1));
                ABWorker.this.f8168a.f().c(new a_0());
                Logger.logI("PinRC.ABWorker", "ab key size：" + hashSet2.size(), "0");
                ArrayList arrayList = new ArrayList(hashSet2);
                ABWorker.this.n(hashSet2.size(), i, aVar.b, com.xunmeng.pinduoduo.arch.config.e.a.F(arrayList), true);
                ABWorker.this.m(arrayList);
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("ab_update_flag", false);
                com.xunmeng.pinduoduo.arch.config.internal.e.d.d(true, j, j4, j2, j3, elapsedRealtime, i, aVar.b, aVar.c == 1, this.perceiveType, false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072oz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", com.xunmeng.pinduoduo.arch.config.internal.d.b().f("abworker_data_uid", "null"), ABWorker.this.j(), com.xunmeng.pinduoduo.arch.config.internal.d.b().f("abworker_ab_header_ver", "null"));
            }
        }

        void combine(ABTask aBTask) {
            long j;
            boolean z = this.immediate | aBTask.immediate;
            this.immediate = z;
            if (z) {
                j = 0;
            } else {
                j = aBTask.toSleep - (this.startMillis - aBTask.startMillis);
            }
            this.toSleep = j;
            if (j < 0) {
                this.toSleep = 0L;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            if (d.c(new Object[0], this, efixTag, false, 4153).f1422a) {
                return;
            }
            do {
                obj = get();
            } while (obj == ABTask.class);
            if (obj != null) {
                if (!com.xunmeng.pinduoduo.arch.config.e.a.G()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072ny", "0");
                    i.c(ErrorCode.UpdateExceptionError.code, "ABTask should not run in other process");
                    return;
                }
                ABWorker.this.e.a();
                long i = ABWorker.i();
                if (!this.immediate && i >= this.compareVer) {
                    Logger.logI("PinRC.ABWorker", "ab has updated, localVersion: " + i + " compareVer: " + this.compareVer, "0");
                    ABWorker.this.c.b(this);
                    long j = this.compareVer;
                    if (i == j) {
                        com.xunmeng.pinduoduo.arch.config.internal.util.d.f(i, j);
                    }
                    ABWorker.this.e.c();
                    return;
                }
                if (this.isFromTitan) {
                    Logger.logI("PinRC.ABWorker", "isFromTitan: " + com.xunmeng.pinduoduo.arch.foundation.c.c().e().h(), "0");
                    com.xunmeng.pinduoduo.arch.config.internal.util.d.f(i, this.compareVer);
                }
                QuickCall a2 = h.a(this.uid, ABWorker.this.b, ABWorker.i(), ABWorker.this.f8168a);
                if (compareAndSet(obj, a2)) {
                    final long elapsedRealtime = SystemClock.elapsedRealtime();
                    final long j2 = elapsedRealtime - this.startMillis;
                    com.xunmeng.pinduoduo.arch.config.internal.e.d.e(true, this.perceiveType, j2, false, com.pushsdk.a.d, com.pushsdk.a.d, false);
                    a2.w(new QuickCall.b<a>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.ab.ABWorker.ABTask.2

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f8170a;

                        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                        public void onFailure(IOException iOException) {
                            if (d.c(new Object[]{iOException}, this, f8170a, false, 20922).f1422a) {
                                return;
                            }
                            Logger.e("PinRC.ABWorker", "Get AB failed. " + iOException.getMessage(), iOException);
                            i.c(ErrorCode.UpdateExceptionError.code, "ab request failed");
                            ABWorker.this.c.b(ABTask.this);
                            ABWorker.this.e.c();
                            com.xunmeng.pinduoduo.arch.config.internal.e.d.g(true, ABTask.this.perceiveType, iOException.getMessage(), "request_error", false);
                        }

                        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                        public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<a> fVar) {
                            if (d.c(new Object[]{fVar}, this, f8170a, false, 20918).f1422a) {
                                return;
                            }
                            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                            a h = fVar.h();
                            if (fVar.c() && h != null) {
                                com.xunmeng.pinduoduo.arch.config.internal.e.d.f(true, ABTask.this.perceiveType, elapsedRealtime2, false, false);
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072mU\u0005\u0007%s", "0", Long.valueOf(h.b));
                                ABTask aBTask = ABTask.this;
                                aBTask.setResultOp(h, j2, aBTask.startMillis, elapsedRealtime2, elapsedRealtime);
                            } else {
                                HashMap hashMap = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "response_is_success", fVar.c() + com.pushsdk.a.d);
                                i.e(ErrorCode.UpdateExceptionError.code, "ab unexpected response", hashMap);
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00072n5\u0005\u0007%s\u0005\u0007%s", "0", fVar.a(), fVar.i());
                                com.xunmeng.pinduoduo.arch.config.internal.e.d.g(true, ABTask.this.perceiveType, fVar.i(), "request_error", false);
                            }
                            ABWorker.this.c.b(ABTask.this);
                            ABWorker.this.e.c();
                        }
                    });
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.config.internal.util.l.a
        public void start(l lVar) {
            if (!d.c(new Object[]{lVar}, this, efixTag, false, 4151).f1422a && get() == ABTask.class) {
                ScheduledFuture<?> scheduleTask = ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#AbWorkerStart", this, this.toSleep, TimeUnit.MILLISECONDS);
                if (!compareAndSet(ABTask.class, scheduleTask)) {
                    scheduleTask.cancel(false);
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("items")

        /* renamed from: a  reason: collision with root package name */
        public List<com.xunmeng.pinduoduo.arch.config.internal.ab.a> f8172a;
        @SerializedName("ab_ver")
        public long b;
        @SerializedName("type")
        public int c = -1;
        @SerializedName("digest")
        public String d;

        public String toString() {
            return "ABEntity{items=" + this.f8172a + ", abVer=" + this.b + ", type=" + this.c + ", digest='" + this.d + "'}";
        }
    }

    public synchronized void h(String str, String str2) {
        String str3;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072n2\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        if (TextUtils.isEmpty(str)) {
            str3 = "onLogout";
        } else {
            str3 = "onLogin";
        }
        String str4 = str3;
        com.xunmeng.pinduoduo.arch.config.internal.e.d.b(true, str4);
        this.c.a(new ABTask(i(), str, false, false, str4));
    }

    public static long i() {
        String f;
        if (t.f()) {
            f = t.c();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nq\u0005\u0007%s", "0", f);
        } else {
            f = com.xunmeng.pinduoduo.arch.config.internal.d.b().f("abworker_ab_header_ver", "0");
        }
        try {
            return Long.parseLong(f);
        } catch (Throwable th) {
            Logger.e("PinRC.ABWorker", "Wrong headerVer: " + f, th);
            return 0L;
        }
    }

    public void l(String str) {
        if (t.f()) {
            t.b(str);
            return;
        }
        String l = Long.toString(i());
        if (l != null && com.xunmeng.pinduoduo.aop_defensor.l.R(l, str)) {
            return;
        }
        t.e(true);
        t.b("0");
        i.b("abVerError", str, l);
    }

    public void m(List<String> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    if (sb.length() + com.xunmeng.pinduoduo.aop_defensor.l.m(str) >= 102400) {
                        this.f8168a.f().c(new b_0(arrayList));
                        arrayList.clear();
                        sb.delete(0, sb.length());
                    }
                    sb.append(str);
                    arrayList.add(str);
                }
            }
            if (!arrayList.isEmpty()) {
                this.f8168a.f().c(new b_0(arrayList));
            }
        }
    }

    public void n(int i, long j, long j2, long j3, boolean z) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "ab_change_key");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_switch_open", z + com.pushsdk.a.d);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ab_change_key_size", Long.valueOf((long) i));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ab_old_version", Long.valueOf(j));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ab_new_version", Long.valueOf(j2));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "key_data_size", Long.valueOf(j3));
        com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10675L, hashMap, null, hashMap2);
    }

    public boolean o(com.xunmeng.pinduoduo.arch.config.internal.ab.a aVar) {
        boolean z;
        boolean z2;
        Map<String, Boolean> f = this.f8168a.l().f();
        Set<String> g = this.f8168a.l().g();
        if (f != null && !g.isEmpty()) {
            Boolean bool = (Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(f, aVar.f8173a);
            if (bool != null && p.g(bool)) {
                z = true;
            } else {
                z = false;
            }
            boolean contains = g.contains(aVar.f8173a);
            if (aVar.c == 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (aVar.b == z && ((contains && z2) || (!z2 && !contains))) {
                return false;
            }
        }
        return true;
    }

    public void q(long j, long j2, String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ab_old_version", j + com.pushsdk.a.d);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ab_new_version", j2 + com.pushsdk.a.d);
        i.e(ErrorCode.UpdateExceptionError.code, str, hashMap);
    }

    public void r(long j, long j2) {
        this.f8168a.f().c(new c_0(j, j2));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072nx\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Long.valueOf(j2));
    }

    public ABWorker(c.a aVar) {
        this.f8168a = aVar;
    }

    public static String k() {
        return com.xunmeng.pinduoduo.arch.config.internal.d.b().f("abworker_data_uid", null);
    }

    public void f(boolean z, String str) {
        if (!com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072mY", "0");
            i.c(ErrorCode.UpdateExceptionError.code, "ab load not update");
            return;
        }
        this.c.a(new ABTask(i(), j(), z, false, str));
    }

    public void g(long j, boolean z) {
        if (j > i()) {
            com.xunmeng.pinduoduo.arch.config.internal.e.d.b(true, "gateway");
            this.c.a(new ABTask(j, j(), this.s.c(), z, "gateway"));
            return;
        }
        UpdateToDate.a("ab").d(true);
    }

    public String j() {
        return m.d().h();
    }

    public boolean p() {
        long c;
        long i = i();
        e<Long> d = this.f8168a.l().d();
        if (d == null) {
            c = 0;
        } else {
            c = p.c(d.get());
        }
        if (c > i) {
            return true;
        }
        return false;
    }
}
