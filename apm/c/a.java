package com.xunmeng.pinduoduo.apm.c;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.c.h;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a r;
    private List<b> o = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public List<c> f6492a = new ArrayList();
    public C0356a b = new C0356a();
    private boolean p = false;
    private boolean q = false;
    public long c = 0;
    public AtomicBoolean d = new AtomicBoolean(false);
    public Map<Integer, f> e = new HashMap();
    public List<b> f = new ArrayList();
    public boolean g = false;
    public Runnable h = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.c.a.1
        @Override // java.lang.Runnable
        public void run() {
            long j;
            long j2;
            if (!a.this.g) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (a.this.d.get()) {
                j = a.this.b.f6494a;
            } else {
                j = a.this.b.b;
            }
            long j3 = (currentTimeMillis - a.this.c) - j;
            long j4 = 0;
            if (j3 < 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071V4\u0005\u0007%s", "0", Long.valueOf(j3));
                PapmThreadPool.b().g(a.this.h);
                PapmThreadPool.b().f(a.this.h, j3 * (-1));
                return;
            }
            a.this.c = currentTimeMillis;
            ArrayList arrayList = new ArrayList();
            HashMap hashMap = new HashMap();
            boolean isEmpty = a.this.e.isEmpty();
            Iterator V = l.V(a.this.f6492a);
            long j5 = 0;
            while (V.hasNext()) {
                f b = ((c) V.next()).b(currentTimeMillis);
                f fVar = (f) l.h(a.this.e, Integer.valueOf(b.f6501a));
                if (isEmpty) {
                    fVar = new f();
                    fVar.f6501a = b.f6501a;
                    fVar.e = j4;
                    fVar.f = j4;
                    fVar.g = j4;
                    fVar.c = b.c;
                    fVar.d = b.d;
                    fVar.b = b.b;
                }
                if (fVar == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Vn\u0005\u0007%d", "0", Integer.valueOf(b.f6501a));
                } else {
                    e a2 = e.a(fVar, b);
                    j5 = fVar.e;
                    Logger.logW("CPUMonitor", "--------" + a2.toString(), "0");
                    arrayList.add(a2);
                    l.I(hashMap, Integer.valueOf(b.f6501a), b);
                }
                j4 = 0;
            }
            if (!isEmpty && l.M(a.this.e) != l.M(hashMap)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071VB\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(l.M(a.this.e)), Integer.valueOf(l.M(hashMap)));
            } else {
                a.this.e = hashMap;
                b bVar = new b(j5, currentTimeMillis, arrayList);
                Logger.logW("CPUMonitor", "=========" + bVar.toString(), "0");
                synchronized (this) {
                    if (l.u(a.this.f) >= 100) {
                        a.this.f.remove(0);
                    }
                    a.this.f.add(bVar);
                }
            }
            if (a.this.d.get()) {
                j2 = a.this.b.f6494a;
            } else {
                j2 = a.this.b.b;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VW\u0005\u0007%s\u0005\u0007%s", "0", a.this.d, Long.valueOf(j2));
            PapmThreadPool.b().g(a.this.h);
            PapmThreadPool.b().f(a.this.h, j2);
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0356a {

        /* renamed from: a  reason: collision with root package name */
        public long f6494a = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        public long b = Consts.UPLOAD_TIME_OUT;

        public boolean c(C0356a c0356a) {
            if (this.f6494a == c0356a.f6494a && this.b == c0356a.b) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "MonitorConfig{foregroundIntervalMs=" + this.f6494a + ", backgroundIntervalMs=" + this.b + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean j() {
        try {
            h.a a2 = h.a();
            this.p = a2.o();
            Logger.logI("CPUMonitor", "SupportChecker.checkSupport " + a2, "0");
            if (!this.p) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071V2", "0");
                g.e(g.f6502a, "init but not support", a2.p());
                return false;
            }
            for (File file : new File("/sys/devices/system/cpu").listFiles()) {
                String name = file.getName();
                if (!TextUtils.isEmpty(name) && name.startsWith("cpu")) {
                    try {
                        int parseInt = Integer.parseInt(name.replace("cpu", com.pushsdk.a.d).trim());
                        c cVar = new c(parseInt);
                        int a3 = cVar.a();
                        if (a3 == 0) {
                            this.f6492a.add(cVar);
                        } else {
                            this.q = true;
                            g.e(g.d, "core init error initRet:" + a3 + ", coreId:" + parseInt, new HashMap());
                            return false;
                        }
                    } catch (NumberFormatException unused) {
                        continue;
                    } catch (Exception e) {
                        Logger.logE("CPUMonitor", "init e2:" + e, "0");
                    }
                }
            }
            if (!this.f6492a.isEmpty()) {
                return true;
            }
            this.q = true;
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Vq", "0");
            g.e(g.b, "init but cores empty", new HashMap());
            return false;
        } catch (Exception e2) {
            String str = "init Exception:" + e2;
            Logger.logE("CPUMonitor", str, "0");
            g.e(g.c, str, new HashMap());
            this.q = true;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Vz\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), this.d);
        if (z) {
            if (!this.d.getAndSet(true)) {
                PapmThreadPool.b().g(this.h);
                PapmThreadPool.b().e(this.h);
            }
        } else if (this.d.getAndSet(false)) {
            PapmThreadPool.b().g(this.h);
            PapmThreadPool.b().e(this.h);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void l(C0356a c0356a) {
        if (this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071VY", "0");
            return;
        }
        this.g = true;
        boolean z = this.p;
        if (z && !this.q) {
            PapmThreadPool.b().g(this.h);
            PapmThreadPool.b().e(this.h);
            if (c0356a != null && !c0356a.c(this.b)) {
                this.b = c0356a;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071W2\u0005\u0007%s", "0", this.b);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071WC\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(this.q));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void m() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071WD", "0");
        this.g = false;
    }

    public synchronized List<b> n(int i) {
        boolean z = this.p;
        if (z && !this.q && this.g) {
            if (this.f.isEmpty()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071WI", "0");
                return null;
            }
            int min = Math.min(l.u(this.f), i);
            List<b> list = this.f;
            return list.subList(l.u(list) - min, l.u(this.f));
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071WH\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(this.q), Boolean.valueOf(this.g));
        return null;
    }

    public static a i() {
        if (r == null) {
            synchronized (a.class) {
                if (r == null) {
                    r = new a();
                }
            }
        }
        return r;
    }

    private a() {
    }
}
