package com.xunmeng.pinduoduo.mmkv_apm;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements com.xunmeng.pinduoduo.mmkv.f {
    private static long e = 300;
    private static final j f = new j();

    @Override // com.xunmeng.pinduoduo.mmkv.f
    public void a(com.xunmeng.pinduoduo.mmkv.h hVar, int i, long j, Map<String, String> map) {
        if (i != -1 && j > e * 10) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "thread_name", Thread.currentThread().getName());
            if (map != null) {
                hashMap.putAll(map);
            }
            HashMap hashMap2 = new HashMap();
            l.I(hashMap2, "cost_time", Long.valueOf(j));
            g(hVar, i, hashMap, hashMap2);
        }
    }

    private static void g(final com.xunmeng.pinduoduo.mmkv.h hVar, final int i, final Map<String, String> map, final Map<String, Long> map2) {
        boolean z;
        com.xunmeng.pinduoduo.mmkv.g gVar = MMKVCompat.f18170a;
        if (gVar != null && gVar.c() && !MMKVCompat.i(hVar, i)) {
            if (com.xunmeng.pinduoduo.mmkv.i.a(50) == 0) {
                z = true;
            } else {
                z = false;
            }
            if (i != 0 || z) {
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.STG).post("MMKVUtils#reportMMKV2CMTV", new Runnable(i, hVar, map, map2) { // from class: com.xunmeng.pinduoduo.mmkv_apm.k

                    /* renamed from: a  reason: collision with root package name */
                    private final int f18179a;
                    private final com.xunmeng.pinduoduo.mmkv.h b;
                    private final Map c;
                    private final Map d;

                    @Override // java.lang.Runnable
                    public void run() {
                        j.h(this.f18179a, this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18179a = i;
                        this.b = hVar;
                        this.c = map;
                        this.d = map2;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(int i, com.xunmeng.pinduoduo.mmkv.h hVar, Map map, Map map2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "errorCode", i + com.pushsdk.a.d);
        l.I(hashMap, "process", MMKVCompat.c);
        l.I(hashMap, "mmkv", hVar.c());
        Map<String, String> e2 = hVar.e();
        hashMap.putAll(e2);
        e2.putAll(map);
        HashMap hashMap2 = new HashMap();
        if (map2 != null) {
            hashMap2.putAll(map2);
        }
        ITracker.cmtKV().E(10294L, hashMap, e2, hashMap2);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static j b() {
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        MMKVCompat.l(this);
    }
}
