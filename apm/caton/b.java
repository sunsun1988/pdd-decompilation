package com.xunmeng.pinduoduo.apm.caton;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Printer;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.protocol.d;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements Printer, com.xunmeng.pinduoduo.apm.e.a {
    private static int D = 1200000;
    private static int E = 600000;
    private static volatile b F = null;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6506a = null;
    public static int b = 5000;
    public static int c = 1000;
    public static int d = 5000;
    public static int e = 1001;
    public static int f = 1002;
    public static int g = 1003;
    public static int h = 1004;
    public static int i = 1005;
    public static int j = 1006;
    public static int k = 100;
    private d G;
    private com.xunmeng.pinduoduo.apm.common.b.g H;
    private Application I;
    private String J;
    private SharedPreferences K;
    private long L;
    private boolean M;
    private h N;
    public PddHandler l;
    volatile boolean m;
    public long n;
    public long p;
    public boolean q;
    public Deque<k> r;
    public Deque<k> s;
    public String t;
    private Set<com.xunmeng.pinduoduo.apm.caton.a.a> O = new HashSet();
    private PddHandler.b P = new PddHandler.b() { // from class: com.xunmeng.pinduoduo.apm.caton.b.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6507a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            if (com.android.efix.d.c(new Object[]{message}, this, f6507a, false, 20188).f1422a) {
                return;
            }
            if (message.what == b.h) {
                b.this.t = (String) message.obj;
                b.this.n = System.currentTimeMillis();
                Message obtainMessage = b.this.l.obtainMessage("CatonPlugin#taskStart", b.e, b.this.t);
                if (b.this.t != null && b.this.t.contains("android.app.ActivityThread$H")) {
                    b.this.l.sendMessage("CatonPlugin#taskStart", obtainMessage);
                } else {
                    b.this.l.sendMessageDelayed("CatonPlugin#taskStart", obtainMessage, 500L);
                }
            } else if (message.what == b.i) {
                if (b.this.l.hasMessages(b.e)) {
                    b.this.l.removeMessages(b.e);
                } else {
                    b.this.l.sendMessage("CatonPlugin#taskEnd", b.this.l.obtainMessage("CatonPlugin#taskEnd", b.f, b.this.t));
                }
            } else {
                k kVar = null;
                if (message.what == b.e) {
                    synchronized (b.this.r) {
                        if (b.this.r.size() > b.k) {
                            try {
                                kVar = b.this.r.pollFirst();
                            } catch (Throwable unused) {
                            }
                            if (kVar == null) {
                                kVar = new k(b.this.t, b.this.n);
                            } else {
                                kVar.a(b.this.t, b.this.n);
                            }
                            b.this.r.addLast(kVar);
                        } else {
                            b.this.r.addLast(new k(b.this.t, b.this.n));
                        }
                    }
                    if (b.this.q && com.xunmeng.pinduoduo.apm.common.c.h().H()) {
                        b.this.o.d();
                        b.this.l.removeMessages(b.j);
                        b.this.l.sendEmptyMessage("CatonPlugin#polling", b.j);
                    }
                } else if (message.what == b.f) {
                    long currentTimeMillis = System.currentTimeMillis();
                    synchronized (b.this.r) {
                        if (!b.this.r.isEmpty()) {
                            b.this.r.peekLast().c(currentTimeMillis);
                        }
                    }
                    long j2 = currentTimeMillis - b.this.n;
                    if (j2 > b.c) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "taskEndRunnable task: " + b.this.t + " cost time: " + j2);
                    }
                    b.this.l.removeMessages(b.j);
                } else if (message.what == b.j) {
                    if (b.this.o.f6511a) {
                        b.this.o.e(SystemClock.uptimeMillis(), Looper.getMainLooper().getThread().getStackTrace());
                    } else {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        b bVar = b.this;
                        boolean y = bVar.y(bVar.o.c, stackTrace);
                        long uptimeMillis = SystemClock.uptimeMillis() - b.this.o.b;
                        if (!y) {
                            double d2 = b.c;
                            Double.isNaN(d2);
                            long j3 = uptimeMillis - ((long) (d2 * 0.5d));
                            if (j3 > b.c) {
                                b bVar2 = b.this;
                                bVar2.v(bVar2.o.c, j3);
                            }
                            b.this.o.e(SystemClock.uptimeMillis(), stackTrace);
                        } else if (uptimeMillis > b.d && SystemClock.uptimeMillis() - b.this.p > b.d) {
                            b bVar3 = b.this;
                            bVar3.v(bVar3.o.c, uptimeMillis);
                            b.this.p = SystemClock.uptimeMillis();
                        }
                    }
                    b.this.l.sendEmptyMessageDelayed("CatonPlugin#polling", b.j, b.c);
                } else if (message.what == b.g) {
                    long c2 = p.c((Long) message.obj);
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (currentTimeMillis2 - c2 > b.b * 2) {
                        synchronized (b.this.s) {
                            if (b.this.s.size() >= 5) {
                                kVar = b.this.s.pollFirst();
                            }
                            if (kVar == null) {
                                kVar = new k("cpu not schedule or process frozen.");
                            }
                            kVar.b(c2 + b.b + 500, currentTimeMillis2 - 500);
                            b.this.s.addLast(kVar);
                        }
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "cpu not schedule or process frozen.");
                    }
                    b.this.l.sendMessageDelayed("CatonPlugin#heartBeat", b.this.l.obtainMessage("CatonPlugin#heartBeat", b.g, Long.valueOf(currentTimeMillis2)), b.b);
                }
            }
        }
    };
    public a o = new a();

    private void Q(com.xunmeng.pinduoduo.apm.common.protocol.d dVar) {
        if (com.android.efix.d.c(new Object[]{dVar}, this, f6506a, false, 20195).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.caton.a aVar = new com.xunmeng.pinduoduo.apm.caton.a(dVar.k(), dVar.n(), dVar.i(), dVar.l());
        synchronized (this.O) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.O));
            while (V.hasNext()) {
                ((com.xunmeng.pinduoduo.apm.caton.a.a) V.next()).c(aVar);
            }
        }
    }

    private void R(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f6506a, false, 20196).f1422a) {
            return;
        }
        this.J = str;
        this.L = this.H.Y();
        this.K.edit().putString("lastUploadStackTraceMd5", this.J).putLong("lastUploadStackTraceTime", this.L).apply();
    }

    private void S() {
        if (com.android.efix.d.c(new Object[0], this, f6506a, false, 20217).f1422a) {
            return;
        }
        this.r = new LinkedList();
        this.s = new LinkedList();
        this.J = com.xunmeng.pinduoduo.aop_defensor.l.Q(this.K, "lastUploadStackTraceMd5", com.pushsdk.a.d);
        this.L = this.K.getLong("lastUploadStackTraceTime", 0L);
    }

    private void T() {
        if (com.android.efix.d.c(new Object[0], this, f6506a, false, 20218).f1422a) {
            return;
        }
        int c2 = this.N.c();
        int e2 = this.G.e();
        k = this.G.f();
        if (c2 <= 0) {
            c2 = 300000;
        }
        if (e2 <= 0) {
            e2 = VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS;
        }
        E = c2;
        c = e2;
        D = c2 * 4;
        if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            E *= 2;
            D *= 2;
        }
    }

    private String U(StackTraceElement[] stackTraceElementArr) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{stackTraceElementArr}, this, f6506a, false, 20219);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (stackTraceElementArr == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement != null) {
                sb.append(stackTraceElement.toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public static b u() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f6506a, true, 20190);
        if (c2.f1422a) {
            return (b) c2.b;
        }
        if (F != null) {
            return F;
        }
        synchronized (b.class) {
            if (F != null) {
                return F;
            }
            F = new b();
            return F;
        }
    }

    @Override // android.util.Printer
    public void println(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f6506a, false, 20209).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        boolean startsWith = str.startsWith(">");
        boolean startsWith2 = str.startsWith("<");
        if (!startsWith && !startsWith2) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "println not start and not end.");
        } else if (startsWith) {
            this.l.sendMessage("CatonPlugin#taskStart", this.l.obtainMessage("CatonPlugin#taskStart", h, str));
        } else {
            this.l.sendMessage("CatonPlugin#taskEnd", this.l.obtainMessage("CatonPlugin#taskEnd", i, str));
        }
    }

    public void v(StackTraceElement[] stackTraceElementArr, long j2) {
        if (com.android.efix.d.c(new Object[]{stackTraceElementArr, new Long(j2)}, this, f6506a, false, 20192).f1422a) {
            return;
        }
        w(U(stackTraceElementArr), null, j2);
    }

    @Override // com.xunmeng.pinduoduo.apm.e.a
    public void w(String str, String str2, long j2) {
        if (com.android.efix.d.c(new Object[]{str, str2, new Long(j2)}, this, f6506a, false, 20193).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened cost: " + j2);
        if (com.xunmeng.pinduoduo.apm.common.protocol.a.a().j() && com.xunmeng.pinduoduo.apm.common.protocol.a.a().k()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened isDebugging, return.");
            return;
        }
        int i2 = c;
        if (j2 > i2 * 60 || j2 <= i2 || !this.N.d(str, j2)) {
            return;
        }
        if (!com.xunmeng.pinduoduo.apm.common.c.h().H()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened process not foreground, return.");
        } else if (this.H.Y() - this.L < E) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened in cd time, return.");
        } else {
            String e2 = com.xunmeng.pinduoduo.apm.common.utils.b.e(str);
            if (TextUtils.isEmpty(e2)) {
                return;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(e2, this.J) && this.H.Y() - this.L < D) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened equal stack trace and in cd time, return.");
                return;
            }
            Map<String, String> i3 = A().i(false);
            if (i3 != null && str2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(i3, "nativeStack", str2);
            }
            com.xunmeng.pinduoduo.apm.common.protocol.d i4 = d.a.a().b("NORMAL").d(this.H.Y()).c(j2).e(str).f(Looper.getMainLooper().getThread().getName()).g(Looper.getMainLooper().getThread().getId()).h(i3).i();
            if (i4 == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened, info is null, return.");
                return;
            }
            Q(i4);
            final JSONObject a2 = com.xunmeng.pinduoduo.apm.common.utils.f.a(i4, this.O);
            if (a2 == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened, json obj is null, return.");
                return;
            }
            PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.caton.b.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6508a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f6508a, false, 20180).f1422a) {
                        return;
                    }
                    String b2 = com.xunmeng.pinduoduo.apm.common.utils.f.b(a2.toString());
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "onCatonHappened, upload filePath is: " + b2);
                    com.xunmeng.pinduoduo.apm.common.utils.f.e(a2, b2);
                }
            });
            R(e2);
        }
    }

    public void x(com.xunmeng.pinduoduo.apm.caton.a.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f6506a, false, 20197).f1422a) {
            return;
        }
        synchronized (this.O) {
            this.O.add(aVar);
        }
    }

    public boolean y(StackTraceElement[] stackTraceElementArr, StackTraceElement[] stackTraceElementArr2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{stackTraceElementArr, stackTraceElementArr2}, this, f6506a, false, 20212);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (stackTraceElementArr.length != stackTraceElementArr2.length) {
            return false;
        }
        int length = stackTraceElementArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (!stackTraceElementArr[i2].equals(stackTraceElementArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public void z(final d dVar) {
        com.xunmeng.pinduoduo.apm.e.e b2;
        long j2;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{dVar}, this, f6506a, false, 20215).f1422a) {
            return;
        }
        this.G = dVar;
        this.H = com.xunmeng.pinduoduo.apm.common.c.h().o();
        this.I = com.xunmeng.pinduoduo.apm.common.c.h().n();
        this.K = com.xunmeng.pinduoduo.apm.common.c.h().x();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "start started: " + this.m);
        if (this.m) {
            return;
        }
        this.m = true;
        c.c();
        this.l = PapmThreadPool.b().j(PapmThreadPool.b().k(PapmThreadPool.PapmThreadBiz.Caton).getLooper(), this.P);
        if (com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.caton.b.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6509a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f6509a, false, 20181).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.utils.f.d();
                }
            });
        }
        boolean a2 = this.N.a();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Caton.CatonPlugin", "start ab_caton_tracker_enable_5130: " + a2);
        if (!a2) {
            return;
        }
        T();
        S();
        final com.xunmeng.pinduoduo.apm.e.c j3 = dVar.j();
        if (j3 == null) {
            b2 = null;
        } else {
            b2 = j3.b();
        }
        PddHandler pddHandler = this.l;
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.caton.b.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6510a;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.e.e b3;
                if (com.android.efix.d.c(new Object[0], this, f6510a, false, 20186).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.apm.e.c cVar = j3;
                if (cVar == null) {
                    b3 = null;
                } else {
                    b3 = cVar.b();
                }
                if (b3 != null && b3.f6607a) {
                    com.xunmeng.pinduoduo.apm.e.d.x().A(j3);
                    com.xunmeng.pinduoduo.apm.e.d.x().r(b.u());
                    return;
                }
                dVar.c(b.this);
            }
        };
        if (b2 != null && b2.c != null) {
            j2 = p.b(b2.c);
        } else {
            j2 = 3000;
        }
        pddHandler.postDelayed("CatonPlugin#addMainLooperPrinter", runnable, j2);
        this.q = (this.N.b() && com.xunmeng.pinduoduo.apm.common.c.h().u()) ? false : false;
        this.l.sendMessageDelayed("CatonPlugin#heartBeat", this.l.obtainMessage("CatonPlugin#heartBeat", g, Long.valueOf(System.currentTimeMillis())), b);
    }

    private b() {
        h lVar;
        boolean j2 = com.xunmeng.pinduoduo.apm.common.protocol.a.a().j();
        this.M = j2;
        if (j2) {
            lVar = new e();
        } else {
            lVar = new l();
        }
        this.N = lVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f6511a;
        public long b;
        public StackTraceElement[] c;

        public void d() {
            this.f6511a = true;
        }

        public void e(long j, StackTraceElement[] stackTraceElementArr) {
            this.f6511a = false;
            this.b = j;
            this.c = stackTraceElementArr;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d A() {
        return this.G;
    }

    public Queue<k> B() {
        return this.r;
    }

    public Queue<k> C() {
        return this.s;
    }
}
