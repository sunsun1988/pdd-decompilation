package com.xunmeng.pinduoduo.cpu;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.TrackScenerio;
import com.xunmeng.pinduoduo.threadpool.at;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    private static long f = -1;
    private static final PddHandler g = HandlerBuilder.generateMain(ThreadBiz.HX).build();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a() {
        synchronized (e.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073fX", "0");
            ThreadPool.getInstance().stopTracks(TrackScenerio.Scenerio_Power);
            h();
            ThreadPool.getInstance().beginTrackTasks(TrackScenerio.Scenerio_Power);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized Map<String, d> b() {
        Map<String, d> j;
        synchronized (e.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gA", "0");
            Queue<at> stopTracks = ThreadPool.getInstance().stopTracks(TrackScenerio.Scenerio_Power);
            long i = i();
            j = j(stopTracks);
            if (i > 0) {
                long k = k(stopTracks, i);
                Logger.logI("APM.TaskMonitor", "collectWithUiThreadInfo total cost:" + i + " system cost:" + k, "0");
                d dVar = (d) l.h(j, "System");
                if (dVar == null) {
                    dVar = new d("System");
                }
                dVar.d += k;
                l.I(j, "System", dVar);
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073hb", "0");
            }
            ThreadPool.getInstance().beginTrackTasks(TrackScenerio.Scenerio_Power);
            h();
        }
        return j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void c() {
        synchronized (e.class) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073hI", "0");
            ThreadPool.getInstance().stopTracks(TrackScenerio.Scenerio_Power);
            i();
        }
    }

    private static void h() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073ia", "0");
        f = -1L;
        g.post("TaskMonitor#startTrackMainThread", f.f13871a);
    }

    private static long i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073iH", "0");
        final long[] jArr = {0};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        g.post("TaskMonitor#endTrackMainThread", new Runnable(jArr, countDownLatch) { // from class: com.xunmeng.pinduoduo.cpu.g

            /* renamed from: a  reason: collision with root package name */
            private final long[] f13872a;
            private final CountDownLatch b;

            @Override // java.lang.Runnable
            public void run() {
                e.d(this.f13872a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13872a = jArr;
                this.b = countDownLatch;
            }
        });
        try {
            countDownLatch.await(1L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
        }
        f = -1L;
        return l.c(jArr, 0);
    }

    private static Map<String, d> j(Queue<at> queue) {
        String str;
        HashMap hashMap = new HashMap();
        for (at atVar : queue) {
            String name = atVar.f22811a.name();
            d dVar = (d) l.h(hashMap, name);
            if (dVar == null) {
                dVar = new d(name);
                l.I(hashMap, name, dVar);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(atVar.b);
            if (TextUtils.isEmpty(atVar.c)) {
                str = com.pushsdk.a.d;
            } else {
                str = "#" + atVar.c;
            }
            sb.append(str);
            String sb2 = sb.toString();
            long j = (Long) l.h(dVar.b, sb2);
            if (j == null) {
                j = 0L;
            }
            l.I(dVar.b, sb2, Long.valueOf(p.c(j) + (atVar.l - atVar.k)));
            dVar.c += atVar.l - atVar.k;
            if (atVar.d == ThreadType.MainThread) {
                Pair pair = (Pair) l.h(dVar.e, sb2);
                if (pair == null) {
                    pair = Pair.create(0L, 0);
                    l.I(dVar.e, sb2, pair);
                }
                l.I(dVar.e, sb2, Pair.create(Long.valueOf(p.c((Long) pair.first) + (atVar.l - atVar.k)), Integer.valueOf(p.b((Integer) pair.second) + 1)));
                dVar.d += atVar.l - atVar.k;
            }
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(long[] jArr, CountDownLatch countDownLatch) {
        jArr[0] = SystemClock.currentThreadTimeMillis() - f;
        countDownLatch.countDown();
        Logger.logI("APM.TaskMonitor", "cost " + l.c(jArr, 0), "0");
    }

    private static long k(Queue<at> queue, long j) {
        for (at atVar : queue) {
            if (atVar.d == ThreadType.MainThread) {
                j -= atVar.l - atVar.k;
            }
        }
        return j;
    }
}
