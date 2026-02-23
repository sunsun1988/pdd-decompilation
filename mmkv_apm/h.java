package com.xunmeng.pinduoduo.mmkv_apm;

import android.util.Pair;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private ConcurrentHashMap<String, Pair<AtomicInteger, a>> d = new ConcurrentHashMap<>();
    private ConcurrentHashMap<String, Pair<AtomicInteger, a>> e = new ConcurrentHashMap<>();
    private final AtomicInteger f = new AtomicInteger(0);
    private final AtomicInteger g = new AtomicInteger(0);
    private final ConcurrentHashMap<b, Integer> h = new ConcurrentHashMap<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        final AtomicInteger f18176a;
        final AtomicInteger b;
        final AtomicInteger c;
        final AtomicInteger d;
        final AtomicInteger e;
        final AtomicInteger f;
        final AtomicInteger g;
        final AtomicInteger h;
        final AtomicInteger i;
        final AtomicInteger j;
        final AtomicInteger k;
        final AtomicInteger l;
        final AtomicInteger m;
        final AtomicInteger n;
        final AtomicInteger o;

        public void p(int i) {
            this.f18176a.incrementAndGet();
            if (i == -100) {
                this.g.incrementAndGet();
            } else if (i == -1) {
                this.f.incrementAndGet();
            } else if (i == 1) {
                this.b.incrementAndGet();
            } else if (i == 2) {
                this.c.incrementAndGet();
            } else if (i == 3) {
                this.d.incrementAndGet();
            } else if (i == 4) {
                this.e.incrementAndGet();
            } else if (i == 100) {
                this.h.incrementAndGet();
            } else if (i == 101) {
                this.i.incrementAndGet();
            } else if (i == 102) {
                this.j.incrementAndGet();
            } else if (i == 103) {
                this.k.incrementAndGet();
            } else if (i == 104) {
                this.l.incrementAndGet();
            } else if (i == 105) {
                this.m.incrementAndGet();
            } else if (i == 106) {
                this.n.incrementAndGet();
            } else {
                this.o.incrementAndGet();
                Logger.logE("MMKVFailureReporter", "updateFailures err no found: " + i, "0");
            }
        }

        public Map<String, Long> q() {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "err_file_invalid", Long.valueOf(this.b.longValue()));
            l.I(hashMap, "err_data_cleaned", Long.valueOf(this.c.longValue()));
            l.I(hashMap, "err_get_key_null", Long.valueOf(this.d.longValue()));
            l.I(hashMap, "err_op_key_null", Long.valueOf(this.e.longValue()));
            l.I(hashMap, "err_native_api", Long.valueOf(this.g.longValue()));
            l.I(hashMap, "err_invalid_file", Long.valueOf(this.h.longValue()));
            l.I(hashMap, "err_truncate", Long.valueOf(this.i.longValue()));
            l.I(hashMap, "err_zerofill", Long.valueOf(this.j.longValue()));
            l.I(hashMap, "err_ashmem_length", Long.valueOf(this.k.longValue()));
            l.I(hashMap, "err_invalid_remap", Long.valueOf(this.l.longValue()));
            l.I(hashMap, "err_key_empty", Long.valueOf(this.m.longValue()));
            l.I(hashMap, "err_data_empty", Long.valueOf(this.n.longValue()));
            l.I(hashMap, "err_other", Long.valueOf(this.f.longValue()));
            l.I(hashMap, "err_unknown", Long.valueOf(this.o.longValue()));
            return hashMap;
        }

        private a() {
            this.f18176a = new AtomicInteger(0);
            this.b = new AtomicInteger(0);
            this.c = new AtomicInteger(0);
            this.d = new AtomicInteger(0);
            this.e = new AtomicInteger(0);
            this.f = new AtomicInteger(0);
            this.g = new AtomicInteger(0);
            this.h = new AtomicInteger(0);
            this.i = new AtomicInteger(0);
            this.j = new AtomicInteger(0);
            this.k = new AtomicInteger(0);
            this.l = new AtomicInteger(0);
            this.m = new AtomicInteger(0);
            this.n = new AtomicInteger(0);
            this.o = new AtomicInteger(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f18177a;
        boolean b;
        boolean c;
        int d;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.d == this.d && bVar.b == this.b && bVar.c == this.c && l.R(bVar.f18177a, this.f18177a);
        }

        public int hashCode() {
            return q.c(this.f18177a, Boolean.valueOf(this.b), Boolean.valueOf(this.c), Integer.valueOf(this.d));
        }

        b(String str, boolean z, boolean z2, int i) {
            this.f18177a = str;
            this.b = z;
            this.c = z2;
            this.d = i;
        }
    }

    private void i(String str, boolean z, int i, a aVar, String str2) {
        String str3;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "module_id", str);
        if (z) {
            str3 = "read";
        } else {
            str3 = "write";
        }
        l.I(hashMap, "read_write", str3);
        l.I(hashMap, "process", MMKVCompat.c);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "module_id", str);
        l.I(hashMap2, "report_id", str2);
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "success_count", Long.valueOf(Integer.valueOf(i).longValue()));
        l.I(hashMap3, "failure_count", Long.valueOf(aVar.f18176a.longValue()));
        hashMap3.putAll(aVar.q());
        k(91348, hashMap, hashMap2, hashMap3);
    }

    private void j(String str, boolean z, boolean z2, int i) {
        String str2;
        String str3;
        String str4;
        b bVar = new b(str, z, z2, i);
        if (!this.h.containsKey(bVar) && this.h.putIfAbsent(bVar, 1) == null) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "module_id", str);
            if (z) {
                str2 = "read";
            } else {
                str2 = "write";
            }
            l.I(hashMap, "read_write", str2);
            l.I(hashMap, "code", i + com.pushsdk.a.d);
            if (z2) {
                str3 = "true";
            } else {
                str3 = "false";
            }
            l.I(hashMap, "is_success", str3);
            k(70228, hashMap, null, null);
            StringBuilder sb = new StringBuilder();
            sb.append("triggered uv report ");
            sb.append(str);
            if (z) {
                str4 = " read ";
            } else {
                str4 = " write " + i;
            }
            sb.append(str4);
            Logger.logI("MMKVFailureReporter", sb.toString(), "0");
        }
    }

    private void k(final int i, final Map<String, String> map, final Map<String, String> map2, final Map<String, Long> map3) {
        com.xunmeng.pinduoduo.mmkv.g gVar = MMKVCompat.f18170a;
        if (gVar != null && gVar.c()) {
            HandlerBuilder.generateWork(ThreadBiz.STG).build().post("MMKVReport#reportPMM", new Runnable(i, map2, map3, map) { // from class: com.xunmeng.pinduoduo.mmkv_apm.i

                /* renamed from: a  reason: collision with root package name */
                private final int f18178a;
                private final Map b;
                private final Map c;
                private final Map d;

                @Override // java.lang.Runnable
                public void run() {
                    h.l(this.f18178a, this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18178a = i;
                    this.b = map2;
                    this.c = map3;
                    this.d = map;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(int i, Map map, Map map2, Map map3) {
        ITracker.PMMReport().customReport(new c.a().q(i).n(map).o(map2).l(map3).v());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str, MMKVDataWithCode mMKVDataWithCode) {
        Pair<AtomicInteger, a> pair = (Pair) l.g(this.d, str);
        if (pair == null) {
            pair = Pair.create(new AtomicInteger(0), new a());
        }
        this.d.putIfAbsent(str, pair);
        Pair pair2 = (Pair) l.g(this.d, str);
        if (pair2 == null) {
            return;
        }
        if (mMKVDataWithCode.isPutDataState()) {
            ((AtomicInteger) pair2.first).getAndIncrement();
        } else {
            ((a) pair2.second).p(mMKVDataWithCode.getCode());
        }
        if (this.f.incrementAndGet() >= 5000) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000741E", "0");
            ConcurrentHashMap<String, Pair<AtomicInteger, a>> concurrentHashMap = this.d;
            this.d = new ConcurrentHashMap<>();
            this.f.set(0);
            String uuid = UUID.randomUUID().toString();
            for (Map.Entry<String, Pair<AtomicInteger, a>> entry : concurrentHashMap.entrySet()) {
                i(entry.getKey(), true, ((AtomicInteger) entry.getValue().first).get(), (a) entry.getValue().second, uuid);
            }
        }
        j(str, true, mMKVDataWithCode.isPutDataState(), mMKVDataWithCode.getCode());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str, MMKVDataWithCode mMKVDataWithCode) {
        Pair<AtomicInteger, a> pair = (Pair) l.g(this.e, str);
        if (pair == null) {
            pair = Pair.create(new AtomicInteger(0), new a());
        }
        this.e.putIfAbsent(str, pair);
        Pair pair2 = (Pair) l.g(this.e, str);
        if (pair2 == null) {
            return;
        }
        if (mMKVDataWithCode.isPutDataState()) {
            ((AtomicInteger) pair2.first).getAndIncrement();
        } else {
            ((a) pair2.second).p(mMKVDataWithCode.getCode());
        }
        if (this.g.incrementAndGet() >= 100) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007426", "0");
            ConcurrentHashMap<String, Pair<AtomicInteger, a>> concurrentHashMap = this.e;
            this.e = new ConcurrentHashMap<>();
            this.g.set(0);
            String uuid = UUID.randomUUID().toString();
            for (Map.Entry<String, Pair<AtomicInteger, a>> entry : concurrentHashMap.entrySet()) {
                i(entry.getKey(), false, ((AtomicInteger) entry.getValue().first).get(), (a) entry.getValue().second, uuid);
            }
        }
        j(str, false, mMKVDataWithCode.isPutDataState(), mMKVDataWithCode.getCode());
    }
}
