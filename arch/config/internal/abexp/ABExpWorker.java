package com.xunmeng.pinduoduo.arch.config.internal.abexp;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.b.f;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.UpdateManager;
import com.xunmeng.pinduoduo.arch.config.internal.abexp.a;
import com.xunmeng.pinduoduo.arch.config.internal.b.i_0;
import com.xunmeng.pinduoduo.arch.config.internal.b.j_0;
import com.xunmeng.pinduoduo.arch.config.internal.c;
import com.xunmeng.pinduoduo.arch.config.internal.util.UpdateToDate;
import com.xunmeng.pinduoduo.arch.config.internal.util.l;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ABExpWorker {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8180a;
    public static final com.xunmeng.pinduoduo.arch.config.internal.a.d h = com.xunmeng.pinduoduo.arch.config.internal.a.d.f8167a;
    public final c.a b;
    public final com.xunmeng.pinduoduo.arch.foundation.a.e<UpdateManager> e;
    public Map<String, Long> f;
    public final l d = new l();
    private final Object r = new Object();
    private boolean s = false;
    private boolean t = false;
    public final com.xunmeng.pinduoduo.arch.config.internal.util.g g = new com.xunmeng.pinduoduo.arch.config.internal.util.g("exp_ab_update");
    public final b i = new b();
    public final com.xunmeng.pinduoduo.arch.foundation.a.e<String> c = com.xunmeng.pinduoduo.arch.config.internal.util.e.d;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public class NewABTask extends AtomicReference<Object> implements l.a, Runnable {
        public static com.android.efix.a efixTag;
        private List<String> forceUpdateKeys;
        private boolean immediate;
        private Long newVer;
        private String perceiveType;
        private long startMillis;
        private long toSleepSec;
        private String uid;

        NewABTask(ABExpWorker aBExpWorker, String str, String str2) {
            this(null, null, false, str, str2);
        }

        private void disPatchChangeKey(List<String> list, long j, a aVar) {
            if (com.android.efix.d.c(new Object[]{list, new Long(j), aVar}, this, efixTag, false, 4193).f1422a) {
                return;
            }
            Logger.logI("PinRC.ABExpWorker", "exp ab Key size: " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
            reportChangeKey(com.xunmeng.pinduoduo.aop_defensor.l.u(list), j, aVar.f8182a, com.xunmeng.pinduoduo.arch.config.e.a.F(list), true);
            ABExpWorker.this.b.f().c(new i_0(list));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void finishTask() {
            if (com.android.efix.d.c(new Object[0], this, efixTag, false, 4205).f1422a) {
                return;
            }
            ABExpWorker.this.d.b(this);
            boolean c = ABExpWorker.this.g.c();
            Logger.logI("PinRC.ABExpWorker", "release lock isSuccess: " + c, "0");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void freeze() {
            Long l;
            if (!com.android.efix.d.c(new Object[0], this, efixTag, false, 4179).f1422a && (l = this.newVer) != null && p.c(l) >= 0) {
                ABExpWorker.this.i.h(p.c(this.newVer));
            }
        }

        private ExpValueDigestConfigInfo getExpValueByConfig() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 4208);
            if (c.f1422a) {
                return (ExpValueDigestConfigInfo) c.b;
            }
            String t = m.j().t("ab_center.exp_value_digest_config", com.pushsdk.a.d);
            if (TextUtils.isEmpty(t)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072pY", "0");
                return null;
            }
            ExpValueDigestConfigInfo expValueDigestConfigInfo = (ExpValueDigestConfigInfo) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(t, ExpValueDigestConfigInfo.class);
            if (expValueDigestConfigInfo == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072q4", "0");
                return null;
            }
            return expValueDigestConfigInfo;
        }

        private void reportChangeKey(int i, long j, long j2, long j3, boolean z) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Long(j), new Long(j2), new Long(j3), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 4215).f1422a) {
                return;
            }
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "exp_ab_change_key");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_switch_open", z + com.pushsdk.a.d);
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "ab_change_key_size", Long.valueOf((long) i));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "exp_ab_old_version", Long.valueOf(j));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "exp_ab_new_version", Long.valueOf(j2));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "key_data_size", Long.valueOf(j3));
            com.xunmeng.pinduoduo.arch.config.internal.util.d.m(10675L, hashMap, null, hashMap2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void retryRequest(long j, long j2, long j3, String str) {
            if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2), new Long(j3), str}, this, efixTag, false, 4197).f1422a) {
                return;
            }
            executeCall(com.xunmeng.pinduoduo.arch.config.b.c.e(ABExpWorker.this.c, this.forceUpdateKeys, j, true, 0L, ABExpWorker.this.b), j, j2, j3, true, str);
        }

        private void saveData(Map<String, String> map, Set<String> set, a aVar, List<String> list) {
            if (com.android.efix.d.c(new Object[]{map, set, aVar, list}, this, efixTag, false, 4213).f1422a) {
                return;
            }
            Pair<com.xunmeng.pinduoduo.arch.foundation.a.e<j>, Set<String>> B = ABExpWorker.this.b.h().B(false, map, set, aVar.c, String.valueOf(aVar.f8182a));
            list.addAll((Collection) B.second);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072qs\u0005\u0007%s", "0", Integer.valueOf(((Set) B.second).size()));
        }

        private void setDelayTime(long j, long j2) {
            if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, efixTag, false, 4162).f1422a) {
                return;
            }
            long c = p.c(this.newVer) + 1577808000;
            if ((System.currentTimeMillis() / 1000) - c < j + j2) {
                double random = Math.random();
                double d = j;
                Double.isNaN(d);
                long j3 = ((long) (random * d)) + j2;
                this.toSleepSec = j3;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nc\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j3), Long.valueOf(c), Long.valueOf(j), Long.valueOf(j2));
            }
        }

        private void setNewUpdateDelayTime() {
            long c;
            long c2;
            long c3;
            if (com.android.efix.d.c(new Object[0], this, efixTag, false, 4156).f1422a) {
                return;
            }
            Map<String, Long> o = ABExpWorker.this.o();
            if (o == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072mM", "0");
                setDelayTime(300L, 0L);
                return;
            }
            Long l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(o, "mainProcessDelayTime");
            long j = 900;
            if (l == null) {
                c = 900;
            } else {
                c = p.c(l);
            }
            if (c <= 0) {
                c = 900;
            }
            if (com.xunmeng.pinduoduo.arch.config.e.a.v()) {
                setDelayTime(c, 0L);
            } else {
                Long l2 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(o, "subProcessRandomDelayTime");
                Long l3 = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(o, "subProcessFixedDelayTime");
                long j2 = 1800;
                if (l2 == null) {
                    c2 = 1800;
                } else {
                    c2 = p.c(l2);
                }
                if (l3 == null) {
                    c3 = 900;
                } else {
                    c3 = p.c(l3);
                }
                if (c2 > 0) {
                    j2 = c2;
                }
                if (c3 > 0) {
                    j = c3;
                }
                setDelayTime(j2, j);
            }
            Logger.logI("PinRC.ABExpWorker", "setDelayTime toSleep: " + this.toSleepSec, "0");
        }

        private void verifyVersion(long j) {
            if (com.android.efix.d.c(new Object[]{new Long(j)}, this, efixTag, false, 4189).f1422a) {
                return;
            }
            if (ABExpWorker.h.f()) {
                ABExpWorker.h.b(Long.valueOf(j));
                return;
            }
            long m = ABExpWorker.this.m();
            if (m == j) {
                return;
            }
            ABExpWorker.h.e(true);
            ABExpWorker.h.b(0L);
            i.b("expVerError", String.valueOf(j), String.valueOf(m));
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0094 A[RETURN] */
        @Override // com.xunmeng.pinduoduo.arch.config.internal.util.l.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean cancel(com.xunmeng.pinduoduo.arch.config.internal.util.l.a r10) {
            /*
                r9 = this;
                r0 = 1
                java.lang.Object[] r1 = new java.lang.Object[r0]
                r2 = 0
                r1[r2] = r10
                com.android.efix.a r3 = com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.NewABTask.efixTag
                r4 = 4166(0x1046, float:5.838E-42)
                com.android.efix.e r1 = com.android.efix.d.c(r1, r9, r3, r2, r4)
                boolean r3 = r1.f1422a
                if (r3 == 0) goto L1b
                java.lang.Object r10 = r1.b
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                return r10
            L1b:
                com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker$NewABTask r10 = (com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.NewABTask) r10
                if (r10 == 0) goto L26
                boolean r1 = r10.immediate
                if (r1 == 0) goto L24
                goto L26
            L24:
                r1 = 0
                goto L27
            L26:
                r1 = 1
            L27:
                java.lang.String r3 = "0"
                java.lang.String r4 = ""
                if (r1 == 0) goto L34
                java.lang.String r10 = "\u0005\u00072ng"
                com.xunmeng.core.log.Logger.logI(r4, r10, r3)
            L32:
                r10 = 1
                goto L72
            L34:
                java.lang.Long r1 = r10.newVer
                if (r1 == 0) goto L71
                java.lang.Long r5 = r9.newVer
                if (r5 == 0) goto L71
                long r5 = com.xunmeng.pinduoduo.aop_defensor.p.c(r1)
                r7 = 0
                int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r1 <= 0) goto L71
                java.lang.Long r1 = r9.newVer
                long r5 = com.xunmeng.pinduoduo.aop_defensor.p.c(r1)
                int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r1 <= 0) goto L71
                java.lang.Long r1 = r10.newVer
                long r5 = com.xunmeng.pinduoduo.aop_defensor.p.c(r1)
                java.lang.Long r1 = r9.newVer
                long r7 = com.xunmeng.pinduoduo.aop_defensor.p.c(r1)
                int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r1 <= 0) goto L71
                r1 = 2
                java.lang.Object[] r1 = new java.lang.Object[r1]
                java.lang.Long r10 = r10.newVer
                r1[r2] = r10
                java.lang.Long r10 = r9.newVer
                r1[r0] = r10
                java.lang.String r10 = "\u0005\u00072nI\u0005\u0007%s\u0005\u0007%s"
                com.xunmeng.core.log.Logger.logI(r4, r10, r3, r1)
                goto L32
            L71:
                r10 = 0
            L72:
                if (r10 == 0) goto L94
                r10 = 0
                java.lang.Object r10 = r9.getAndSet(r10)
                boolean r1 = r10 instanceof java.util.concurrent.ScheduledFuture
                if (r1 == 0) goto L83
                java.util.concurrent.ScheduledFuture r10 = (java.util.concurrent.ScheduledFuture) r10
                r10.cancel(r2)
                goto L8c
            L83:
                boolean r1 = r10 instanceof com.xunmeng.pinduoduo.arch.config.b.f
                if (r1 == 0) goto L8c
                com.xunmeng.pinduoduo.arch.config.b.f r10 = (com.xunmeng.pinduoduo.arch.config.b.f) r10
                r10.d()
            L8c:
                com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker r10 = com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.this
                com.xunmeng.pinduoduo.arch.config.internal.util.g r10 = r10.g
                r10.c()
                return r0
            L94:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.NewABTask.cancel(com.xunmeng.pinduoduo.arch.config.internal.util.l$a):boolean");
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            long c;
            if (com.android.efix.d.c(new Object[0], this, efixTag, false, 4175).f1422a) {
                return;
            }
            do {
                obj = get();
            } while (obj == NewABTask.class);
            if (obj != null) {
                if (!com.xunmeng.pinduoduo.arch.config.e.a.G()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072oj", "0");
                    i.c(ErrorCode.UpdateExceptionError.code, "NewABTask should not run in other process");
                    return;
                }
                ABExpWorker.this.g.a();
                long m = ABExpWorker.this.m();
                Long l = this.newVer;
                if (l != null && m >= p.c(l)) {
                    Logger.logW("PinRC.ABExpWorker", "update ab curVer: " + m + " newVer: " + this.newVer, "0");
                    return;
                }
                Long l2 = this.newVer;
                long j = 0;
                if (l2 == null) {
                    c = 0;
                } else {
                    c = p.c(l2);
                }
                com.xunmeng.pinduoduo.arch.config.internal.util.d.g(m, c);
                ExpValueDigestConfigInfo expValueByConfig = getExpValueByConfig();
                if (expValueByConfig != null) {
                    j = expValueByConfig.expVer;
                }
                com.xunmeng.pinduoduo.arch.config.b.f<a> e = com.xunmeng.pinduoduo.arch.config.b.c.e(ABExpWorker.this.c, this.forceUpdateKeys, m, false, j, ABExpWorker.this.b);
                if (compareAndSet(obj, e)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072oo", "0");
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072op", "0");
                    executeCall(e, m, elapsedRealtime - this.startMillis, elapsedRealtime, false, com.pushsdk.a.d);
                }
            }
        }

        NewABTask(Long l, List<String> list, boolean z, String str, String str2) {
            super(NewABTask.class);
            this.newVer = l;
            this.uid = str;
            this.forceUpdateKeys = list;
            this.toSleepSec = 0L;
            this.perceiveType = str2;
            this.startMillis = SystemClock.elapsedRealtime();
            this.immediate = !z;
            if (z && l != null) {
                setNewUpdateDelayTime();
            }
        }

        private void executeCall(final com.xunmeng.pinduoduo.arch.config.b.f<a> fVar, final long j, final long j2, final long j3, final boolean z, String str) {
            if (com.android.efix.d.c(new Object[]{fVar, new Long(j), new Long(j2), new Long(j3), new Byte(z ? (byte) 1 : (byte) 0), str}, this, efixTag, false, 20958).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.arch.config.internal.e.d.e(false, this.perceiveType, j2, z, str, String.valueOf(ABExpWorker.this.i.i()), fVar instanceof com.xunmeng.pinduoduo.arch.config.b.b);
            fVar.c(new f.a<a>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.NewABTask.1
                public static com.android.efix.a c;

                @Override // com.xunmeng.pinduoduo.arch.config.b.f.a
                public void b(IOException iOException) {
                    if (com.android.efix.d.c(new Object[]{iOException}, this, c, false, 20932).f1422a) {
                        return;
                    }
                    Logger.e("PinRC.ABExpWorker", "Get NewAB failed. " + iOException.getMessage() + " isRetry: " + z, iOException);
                    NewABTask.this.freeze();
                    NewABTask.this.finishTask();
                    com.xunmeng.pinduoduo.arch.config.internal.e.d.g(false, NewABTask.this.perceiveType, iOException.getMessage(), "request_error", fVar instanceof com.xunmeng.pinduoduo.arch.config.b.b);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.b.f.a
                public void a(com.xunmeng.pinduoduo.arch.config.b.g<a> gVar) {
                    if (com.android.efix.d.c(new Object[]{gVar}, this, c, false, 20927).f1422a) {
                        return;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() - j3;
                    a a2 = gVar.a();
                    if (gVar.b() && a2 != null) {
                        com.xunmeng.pinduoduo.arch.config.internal.e.d.f(false, NewABTask.this.perceiveType, elapsedRealtime, z, fVar instanceof com.xunmeng.pinduoduo.arch.config.b.b);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072nd\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Long.valueOf(a2.f8182a));
                        ABExpWorker.this.i.g();
                        NewABTask newABTask = NewABTask.this;
                        Pair result = newABTask.setResult(a2, j2, newABTask.startMillis, elapsedRealtime, j3, z);
                        if (!z && !p.g((Boolean) result.first)) {
                            NewABTask.this.retryRequest(j, j2, j3, (String) result.second);
                            return;
                        } else {
                            NewABTask.this.finishTask();
                            return;
                        }
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072nf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", gVar.c(), gVar.d(), Boolean.valueOf(z));
                    NewABTask.this.freeze();
                    com.xunmeng.pinduoduo.arch.config.internal.e.d.g(false, NewABTask.this.perceiveType, gVar.d(), "request_error", fVar instanceof com.xunmeng.pinduoduo.arch.config.b.b);
                    NewABTask.this.finishTask();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Pair<Boolean, String> setResult(a aVar, long j, long j2, long j3, long j4, boolean z) {
            long j5;
            Boolean bool;
            Iterator<Map.Entry<String, a.C0452a>> it;
            HashSet hashSet;
            Map map;
            Boolean bool2 = true;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, new Long(j), new Long(j2), new Long(j3), new Long(j4), new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 4181);
            if (c.f1422a) {
                return (Pair) c.b;
            }
            long m = ABExpWorker.this.m();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (aVar.f8182a < ABExpWorker.this.m()) {
                return new Pair<>(bool2, "entity.version < curVer()");
            }
            Logger.logI("PinRC.ABExpWorker", "digest: " + aVar.d, "0");
            if (TextUtils.isEmpty(aVar.d)) {
                return new Pair<>(bool2, com.pushsdk.a.d);
            }
            com.xunmeng.pinduoduo.arch.config.internal.d.b e = ABExpWorker.this.b.e();
            if (aVar.b != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(aVar.b, e.b("newab_protocol_version", com.pushsdk.a.d))) {
                e.a("newab_protocol_version", aVar.b);
                ABExpWorker.this.b.i().c();
            }
            if (aVar.f == null) {
                aVar.f = new HashMap(0);
            }
            if (aVar.g == null) {
                aVar.g = new HashMap(0);
            }
            ArrayList arrayList = new ArrayList();
            try {
                HashMap hashMap = new HashMap(aVar.f.size() + aVar.g.size());
                HashSet hashSet2 = new HashSet();
                HashMap hashMap2 = new HashMap();
                ExpValueDigestConfigInfo expValueDigestConfigInfo = null;
                if (isSupportExpValueByConfig(aVar)) {
                    expValueDigestConfigInfo = getExpValueByConfig();
                }
                ExpValueDigestConfigInfo expValueDigestConfigInfo2 = expValueDigestConfigInfo;
                Iterator<Map.Entry<String, a.C0452a>> it2 = aVar.f.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry<String, a.C0452a> next = it2.next();
                    if (next != null && !TextUtils.isEmpty(next.getKey())) {
                        it = it2;
                        String key = next.getKey();
                        a.C0452a value = next.getValue();
                        bool = bool2;
                        try {
                            if (value.e) {
                                hashMap2.put(key, value.toString());
                                hashSet2.add(key);
                            } else if (TextUtils.isEmpty(value.g)) {
                                hashMap2.put(key, value.toString());
                                hashMap.put(key, com.xunmeng.pinduoduo.arch.config.internal.util.a.a(a.b.e(value)));
                            } else if (expValueDigestConfigInfo2 == null) {
                                Logger.logW("PinRC.ABExpWorker", "setResult expValueDigestConfigInfo is expValueDigestConfigInfo" + expValueDigestConfigInfo2, "0");
                                return new Pair<>(false, "config info is null");
                            } else {
                                j5 = m;
                                if (value.h != 1) {
                                    try {
                                        if (expValueDigestConfigInfo2.digestInfoMap == null) {
                                            return new Pair<>(false, "digestInfoMap info is null");
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        Logger.e("PinRC.ABExpWorker", "save data exception:", e);
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pp\u0005\u0007%s", "0", Long.valueOf(aVar.f8182a));
                                        ABExpWorker.this.n(aVar.f8182a);
                                        verifyVersion(aVar.f8182a);
                                        com.xunmeng.pinduoduo.arch.config.internal.d.b().e("ab_exp_worker_data_uid", this.uid);
                                        com.xunmeng.pinduoduo.arch.config.internal.d.b().e("exp_ab_digest", aVar.d);
                                        ABExpWorker.this.b.e().e(com.xunmeng.pinduoduo.arch.config.e.a.I(), true);
                                        UpdateToDate.a("exp").d(true);
                                        ABExpWorker.this.b.f().c(new j_0(String.valueOf(aVar.f8182a), 3));
                                        long j6 = j5;
                                        disPatchChangeKey(arrayList, j6, aVar);
                                        ABExpWorker.this.e.get().c(UpdateManager.ResourceType.MONICA);
                                        com.xunmeng.pinduoduo.arch.config.internal.d.b().g("ab_exp_update_flag", false);
                                        com.xunmeng.pinduoduo.arch.config.internal.e.d.d(false, j, j4, j2, j3, elapsedRealtime, j6, aVar.f8182a, aVar.c, this.perceiveType, z);
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072pB\u0005\u0007%s\u0005\u0007%s", "0", this.uid, m.d().h());
                                        return new Pair<>(bool, "success");
                                    }
                                }
                                if (value.h == 1 && expValueDigestConfigInfo2.encryptedDigestInfoMap == null) {
                                    return new Pair<>(false, "encryptedDigestInfoMap info is null");
                                }
                                hashSet = hashSet2;
                                if (expValueDigestConfigInfo2.expVer != aVar.f8182a) {
                                    return new Pair<>(false, "configVersion not equal");
                                }
                                if (value.h == 1) {
                                    map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(expValueDigestConfigInfo2.encryptedDigestInfoMap, key);
                                } else {
                                    map = (Map) com.xunmeng.pinduoduo.aop_defensor.l.h(expValueDigestConfigInfo2.digestInfoMap, key);
                                }
                                if (map == null) {
                                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072oV", "0");
                                    return new Pair<>(false, "digestInfo is null");
                                }
                                value.c = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, value.g);
                                hashMap2.put(key, value.toString());
                                hashMap.put(key, com.xunmeng.pinduoduo.arch.config.internal.util.a.a(a.b.e(value)));
                                hashSet2 = hashSet;
                                it2 = it;
                                m = j5;
                                bool2 = bool;
                            }
                            it2 = it;
                            bool2 = bool;
                        } catch (Exception e3) {
                            e = e3;
                            j5 = m;
                        }
                    }
                    j5 = m;
                    it = it2;
                    bool = bool2;
                    hashSet = hashSet2;
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072oQ", "0");
                    hashSet2 = hashSet;
                    it2 = it;
                    m = j5;
                    bool2 = bool;
                }
                j5 = m;
                bool = bool2;
                saveData(hashMap, hashSet2, aVar, arrayList);
                com.xunmeng.pinduoduo.arch.config.e.a.y("PinRC.ABExpWorker", hashMap2, String.valueOf(aVar.f8182a));
            } catch (Exception e4) {
                e = e4;
                j5 = m;
                bool = bool2;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pp\u0005\u0007%s", "0", Long.valueOf(aVar.f8182a));
            ABExpWorker.this.n(aVar.f8182a);
            verifyVersion(aVar.f8182a);
            com.xunmeng.pinduoduo.arch.config.internal.d.b().e("ab_exp_worker_data_uid", this.uid);
            com.xunmeng.pinduoduo.arch.config.internal.d.b().e("exp_ab_digest", aVar.d);
            ABExpWorker.this.b.e().e(com.xunmeng.pinduoduo.arch.config.e.a.I(), true);
            UpdateToDate.a("exp").d(true);
            ABExpWorker.this.b.f().c(new j_0(String.valueOf(aVar.f8182a), 3));
            long j62 = j5;
            disPatchChangeKey(arrayList, j62, aVar);
            ABExpWorker.this.e.get().c(UpdateManager.ResourceType.MONICA);
            com.xunmeng.pinduoduo.arch.config.internal.d.b().g("ab_exp_update_flag", false);
            com.xunmeng.pinduoduo.arch.config.internal.e.d.d(false, j, j4, j2, j3, elapsedRealtime, j62, aVar.f8182a, aVar.c, this.perceiveType, z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pB\u0005\u0007%s\u0005\u0007%s", "0", this.uid, m.d().h());
            return new Pair<>(bool, "success");
        }

        @Override // com.xunmeng.pinduoduo.arch.config.internal.util.l.a
        public void start(l lVar) {
            if (!com.android.efix.d.c(new Object[]{lVar}, this, efixTag, false, 4170).f1422a && get() == NewABTask.class) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nM\u0005\u0007%d", "0", Long.valueOf(this.toSleepSec));
                ScheduledFuture<?> scheduleTask = ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#AbExpWorkStart", this, this.toSleepSec, TimeUnit.SECONDS);
                if (!compareAndSet(NewABTask.class, scheduleTask)) {
                    scheduleTask.cancel(false);
                }
            }
        }

        private boolean isSupportExpValueByConfig(a aVar) {
            return aVar.e;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("exp_ver")

        /* renamed from: a  reason: collision with root package name */
        public long f8182a;
        @SerializedName("p")
        public String b;
        @SerializedName("diff_tag")
        public boolean c;
        @SerializedName("digest")
        public String d;
        @SerializedName("cfg_tag")
        public boolean e;
        @SerializedName("ks")
        public Map<String, a.C0452a> f;
        @SerializedName("ps")
        public Map<String, Map<String, List<String>>> g;
    }

    public static String q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8180a, true, 4180);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.arch.config.internal.d.b().f("ab_exp_worker_data_uid", null);
    }

    private String u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8180a, false, 4150);
        if (c.f1422a) {
            return (String) c.b;
        }
        return m.d().h();
    }

    public void j(List<String> list, Long l, String str) {
        boolean z;
        if (com.android.efix.d.c(new Object[]{list, l, str}, this, f8180a, false, 4146).f1422a) {
            return;
        }
        if (!com.xunmeng.pinduoduo.arch.config.e.a.G()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072mO", "0");
            i.c(ErrorCode.UpdateExceptionError.code, "ab load not update");
            return;
        }
        if (l != null) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mP\u0005\u0007%s", "0", Boolean.valueOf(z));
        com.xunmeng.pinduoduo.arch.config.internal.e.d.b(false, str);
        this.d.a(new NewABTask(l, list, z, u(), str));
    }

    public void k(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f8180a, false, 4152).f1422a) {
            return;
        }
        long m = m();
        if (j > m) {
            com.xunmeng.pinduoduo.arch.config.internal.e.d.b(false, "gateway");
            if (this.i.f(j)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072na\u0005\u0007%d", "0", Long.valueOf(j));
                return;
            }
            long j2 = (((j - m) / 60) / 60) / 24;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ni\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(m), Long.valueOf(j2));
            if (!this.t && j2 > com.xunmeng.pinduoduo.arch.config.e.g.l()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nF\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(j2));
                this.d.a(new NewABTask(Long.valueOf(j), null, false, u(), "gateway"));
                this.t = true;
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nG\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(j2));
            this.d.a(new NewABTask(Long.valueOf(j), null, true, u(), "gateway"));
            return;
        }
        UpdateToDate.a("exp").d(true);
    }

    public synchronized void l(String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f8180a, false, 4161).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072nO\u0005\u0007%s", "0", str);
        if (TextUtils.isEmpty(str)) {
            str2 = "onLogout";
        } else {
            str2 = "onLogin";
        }
        com.xunmeng.pinduoduo.arch.config.internal.e.d.b(false, str2);
        this.d.a(new NewABTask(this, str, str2));
    }

    public long m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8180a, false, 4165);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        com.xunmeng.pinduoduo.arch.config.internal.a.d dVar = h;
        if (dVar.f()) {
            long c2 = p.c(dVar.c());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072oh\u0005\u0007%s", "0", Long.valueOf(c2));
            return c2;
        }
        return this.b.e().d("key_monica_version", 0L);
    }

    public void n(long j) {
        if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f8180a, false, 4169).f1422a) {
            return;
        }
        this.b.e().c("key_monica_version", j);
    }

    public Map<String, Long> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8180a, false, 4172);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, Long> map = this.f;
        if (map != null) {
            return map;
        }
        synchronized (this.r) {
            if (!this.s) {
                m.af("config.exp_ab_update_delay_time", false, new com.xunmeng.pinduoduo.arch.config.e() { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.1
                    public static com.android.efix.a b;

                    @Override // com.xunmeng.pinduoduo.arch.config.e
                    public void a(String str, String str2, String str3) {
                        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, b, false, 4131).f1422a) {
                            return;
                        }
                        Logger.logI("PinRC.ABExpWorker", "getDelayTimeMap update key: " + str + " cur: " + str3, "0");
                        ABExpWorker aBExpWorker = ABExpWorker.this;
                        aBExpWorker.f = aBExpWorker.p();
                    }
                });
                this.s = true;
            }
            this.f = p();
            Logger.logI("PinRC.ABExpWorker", "getDelayTimeMap  updateDelayTimeMap: " + this.f, "0");
        }
        return this.f;
    }

    public Map<String, Long> p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8180a, false, 4177);
        if (c.f1422a) {
            return (Map) c.b;
        }
        String b2 = com.xunmeng.pinduoduo.arch.config.internal.util.f.a().b("config.exp_ab_update_delay_time", "{\"mainProcessDelayTime\":900,\"subProcessRandomDelayTime\":1200,\"subProcessFixedDelayTime\":900}");
        if (TextUtils.isEmpty(b2)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072os", "0");
            return null;
        }
        return (Map) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(b2, new TypeToken<Map<String, Long>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.abexp.ABExpWorker.2
        }.getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8183a;
        private static final int[] j = {1, 5, 25, com.xunmeng.pinduoduo.event.error.ErrorCode.EVENT_NETWORK_NO_CALLBACK, 625, 1250};
        long b;
        long c;
        long d;
        final AtomicInteger e;

        boolean f(long j2) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j2)}, this, f8183a, false, 4138);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (j2 != this.b) {
                return false;
            }
            int[] iArr = j;
            int i = iArr[Math.min(this.e.get(), iArr.length - 1)];
            if (System.currentTimeMillis() - this.c < i * 1000) {
                Logger.logI("PinRC.ABExpWorker", "isFrozen frozenTime: " + i, "0");
                this.d = (long) i;
                if (i != 5 && i != iArr[iArr.length - 1]) {
                    com.xunmeng.pinduoduo.arch.config.b.c.b(false);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ta\u0005\u0007%s", "0", Integer.valueOf(i));
                } else {
                    com.xunmeng.pinduoduo.arch.config.b.c.b(true);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072SE", "0");
                }
                return true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nb", "0");
            return false;
        }

        void g() {
            if (com.android.efix.d.c(new Object[0], this, f8183a, false, 4141).f1422a) {
                return;
            }
            this.b = 0L;
            this.c = 0L;
            this.d = 0L;
            this.e.set(0);
            com.xunmeng.pinduoduo.arch.config.b.c.b(false);
        }

        void h(long j2) {
            if (com.android.efix.d.c(new Object[]{new Long(j2)}, this, f8183a, false, 4143).f1422a || j2 < 0) {
                return;
            }
            if (this.c > 0 && System.currentTimeMillis() - this.c > 3600000) {
                Logger.logI("PinRC.ABExpWorker", "Reset Monica FreezeVer up to half hour. " + toString(), "0");
                g();
                return;
            }
            if (this.b == j2) {
                this.e.incrementAndGet();
            } else {
                this.b = j2;
                this.d = j[0];
                this.e.set(1);
                com.xunmeng.pinduoduo.arch.config.b.c.b(false);
            }
            this.c = System.currentTimeMillis();
            Logger.logD("PinRC.ABExpWorker", "Freeze Monica version due to upgrade fail. " + toString(), "0");
        }

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8183a, false, 4144);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "FreezeVer{version=" + this.b + ", time=" + this.c + ", curFrozenTime=" + this.d + ", count=" + this.e + '}';
        }

        private b() {
            this.d = 0L;
            this.e = new AtomicInteger(0);
        }

        public long i() {
            return this.d;
        }
    }

    public ABExpWorker(c.a aVar, com.xunmeng.pinduoduo.arch.foundation.a.e<UpdateManager> eVar) {
        this.b = aVar;
        this.e = eVar;
    }
}
