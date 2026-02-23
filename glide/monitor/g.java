package com.xunmeng.pinduoduo.glide.monitor;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g implements com.bumptech.glide.f.d {
    public final Map<Long, com.bumptech.glide.load.b.b> e;
    public final Map<Long, com.bumptech.glide.load.b.b> f;
    public final List<Long> g;
    private final AtomicBoolean n;
    private final AtomicBoolean o;
    private long p;
    private long q;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final g f15573a = new g();
    }

    @Override // com.bumptech.glide.f.d
    public void b(long j, com.bumptech.glide.load.b.b bVar, int i) {
        if (bVar != null) {
            if (i != 0) {
                if (i == 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(this.f, Long.valueOf(j), bVar);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, Long.valueOf(j), bVar);
            return;
        }
        this.g.add(Long.valueOf(j));
    }

    @Override // com.bumptech.glide.f.d
    public void c(String str, long j, com.bumptech.glide.load.b.b bVar, int i) {
        long j2;
        if (bVar != null) {
            j2 = bVar.e;
            if (i != 0) {
                if (i == 1) {
                    this.f.remove(Long.valueOf(j));
                }
            } else {
                this.e.remove(Long.valueOf(j));
            }
        } else {
            this.g.remove(Long.valueOf(j));
            j2 = -1;
        }
        if (this.n.get() || this.o.get()) {
            if (j2 != -1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yv\u0005\u0007%d\u0005\u0007%b\u0005\u0007%b", "0", Long.valueOf(j2), Boolean.valueOf(this.n.get()), Boolean.valueOf(this.o.get()));
            } else if (com.bumptech.glide.i.e.c(this.q) < 2500) {
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073yF\u0005\u0007%s\u0005\u0007%b\u0005\u0007%b", "0", str, Boolean.valueOf(this.n.get()), Boolean.valueOf(this.o.get()));
                this.q = com.bumptech.glide.i.e.b();
            }
        }
    }

    public void i() {
        this.o.set(false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073y6", "0");
    }

    public void j() {
        this.n.set(false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073y7", "0");
    }

    public void k() {
        this.o.set(true);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073y8", "0");
    }

    public void l(long j) {
        this.n.set(true);
        ThreadPool.getInstance().delayTask(ThreadBiz.Image, "ImageRunnableMonitor#appGoToBack", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.glide.monitor.g.1
            @Override // java.lang.Runnable
            public void run() {
                String str;
                int M = com.xunmeng.pinduoduo.aop_defensor.l.M(g.this.e);
                int M2 = com.xunmeng.pinduoduo.aop_defensor.l.M(g.this.f);
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(g.this.g);
                String str2 = "go to back running info";
                if (M <= 0 && M2 <= 0 && u <= 0) {
                    str = "go to back running info is empty";
                } else {
                    if (M > 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("go to back running info");
                        sb.append(", diskSize: ");
                        sb.append(M);
                        sb.append(", loadId list:");
                        g gVar = g.this;
                        sb.append(gVar.m(gVar.e));
                        str2 = sb.toString();
                    }
                    if (M2 > 0) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append(", sourceSize: ");
                        sb2.append(M2);
                        sb2.append(", loadId list:");
                        g gVar2 = g.this;
                        sb2.append(gVar2.m(gVar2.f));
                        str = sb2.toString();
                    } else {
                        str = str2;
                    }
                    if (u > 0) {
                        str = str + ", dynamicSize: " + u;
                    }
                }
                Logger.logI("Image.RunnableMonitor", str, "0");
            }

            @Override // com.xunmeng.pinduoduo.threadpool.an
            public String getSubName() {
                return ao.a(this);
            }

            @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
            public boolean isNoLog() {
                return z.a(this);
            }
        }, j);
    }

    public String m(Map<Long, com.bumptech.glide.load.b.b> map) {
        com.bumptech.glide.load.b.b bVar;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, com.bumptech.glide.load.b.b> entry : map.entrySet()) {
            com.bumptech.glide.load.b.b value = entry.getValue();
            if ((value instanceof com.bumptech.glide.load.b.b) && (bVar = value) != null) {
                arrayList.add(Long.valueOf(bVar.e));
            }
        }
        return arrayList.toString();
    }

    private g() {
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = 0L;
        this.q = 0L;
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap();
        this.g = new CopyOnWriteArrayList();
    }

    private void r(Map<Long, com.bumptech.glide.load.b.b> map, int i) {
        com.bumptech.glide.load.b.b bVar;
        int M = com.xunmeng.pinduoduo.aop_defensor.l.M(map);
        if (M > 0) {
            for (Map.Entry<Long, com.bumptech.glide.load.b.b> entry : map.entrySet()) {
                com.bumptech.glide.load.b.b value = entry.getValue();
                if ((value instanceof com.bumptech.glide.load.b.b) && (bVar = value) != null) {
                    Logger.logI("Image.RunnableMonitor", "poolNum:" + i + ", size:" + M + bVar.bz(), "0");
                }
            }
            return;
        }
        Logger.logI("Image.RunnableMonitor", "threadPoolNum:" + i + ", jobs.size() = 0", "0");
    }

    @Override // com.bumptech.glide.f.d
    public void d(int i) {
        if (com.bumptech.glide.g.a().B() || com.bumptech.glide.i.e.c(this.p) < 500) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                r(this.f, i);
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.g) > 0) {
                    Logger.logI("Image.RunnableMonitor", "poolNum:" + i + ", dynamicImageRunnableIds.size:" + com.xunmeng.pinduoduo.aop_defensor.l.u(this.g), "0");
                }
            }
        } else {
            r(this.e, i);
        }
        this.p = com.bumptech.glide.i.e.b();
    }

    public static g h() {
        return a.f15573a;
    }
}
