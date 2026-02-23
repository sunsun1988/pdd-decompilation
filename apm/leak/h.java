package com.xunmeng.pinduoduo.apm.leak;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.arch.lifecycle.ViewModel;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.q;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.memorydump.JavaHeapDumper;
import com.xunmeng.pinduoduo.apm.common.d.c;
import com.xunmeng.pinduoduo.apm.common.protocol.BaseReportInfo;
import com.xunmeng.pinduoduo.apm.common.protocol.EventType;
import com.xunmeng.pinduoduo.apm.common.protocol.ExtraInfo;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class h {
    private static volatile h M;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6659a;
    private volatile boolean N;
    private volatile boolean O;
    private com.xunmeng.pinduoduo.apm.common.b.g Q;
    public PddHandler g;
    public com.xunmeng.pinduoduo.apm.leak.a.c h;
    com.xunmeng.pinduoduo.apm.leak.a.e j;
    public boolean k;
    public long l;
    public String m;
    long b = 90000;
    public List<RefWatcher> c = new ArrayList();
    List<RefWatcher> d = new ArrayList();
    public Set<com.xunmeng.pinduoduo.apm.leak.a.a> e = new HashSet();
    public HashSet<String> f = new HashSet<>();
    private boolean P = false;
    public volatile int i = 0;
    public int n = 0;
    public Runnable o = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.1
        @Override // java.lang.Runnable
        public void run() {
            long j;
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.c);
            boolean z = false;
            while (V.hasNext()) {
                RefWatcher refWatcher = (RefWatcher) V.next();
                refWatcher.refreshGcTime();
                if (refWatcher.isTargetReclaimed()) {
                    V.remove();
                } else if (refWatcher.isTargetLeak()) {
                    z = true;
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak find: " + refWatcher.getTarget().get());
                }
            }
            if (h.this.k) {
                if (z && h.this.v()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "post dumpHprofRunnable.");
                    h.this.g.post("LeakDetector#dumpHprof", h.this.r);
                }
                h.this.g.post("LeakDetector#check2Upload", h.this.p);
            } else {
                if (z && !com.xunmeng.pinduoduo.apm.common.c.h().H()) {
                    if (h.this.v()) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "post dumpHprofRunnable.");
                        h.this.g.post("LeakDetector#dumpHprof", h.this.r);
                    }
                    if (h.this.h.c()) {
                        h.this.g.post("LeakDetector#repair", h.this.s);
                    }
                }
                if (com.xunmeng.pinduoduo.apm.common.c.h().H()) {
                    h.this.g.post("LeakDetector#check2Upload", h.this.p);
                }
            }
            if (!h.this.c.isEmpty() && SystemClock.uptimeMillis() - RefWatcher.sGcTime > 120000) {
                h.this.x(new Object());
            }
            PddHandler pddHandler = h.this.g;
            Runnable runnable = h.this.o;
            if (h.this.c.isEmpty()) {
                j = 90000;
            } else {
                j = 30000;
            }
            pddHandler.postDelayed("LeakDetector#leakDetect", runnable, j);
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "leak detector pooling check");
        }
    };
    public Runnable p = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.13
        @Override // java.lang.Runnable
        public void run() {
            if (h.this.w()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "check2UploadRunnable canUploadHprof.");
                h.this.g.removeCallbacks(h.this.q);
                h.this.g.postDelayed("LeakDetector#uploadHprof", h.this.q, 5000L);
            }
        }
    };
    public Runnable q = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.2

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6665a;

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (com.android.efix.d.c(new Object[0], this, f6665a, false, 3197).f1422a) {
                return;
            }
            String h = a.h();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "uploadHprofRunnable filePath ：" + h);
            if (TextUtils.isEmpty(h)) {
                return;
            }
            final File file = new File(h);
            long length = file.length();
            String name = file.getName();
            int b = g.b(name);
            long currentTimeMillis = System.currentTimeMillis();
            com.xunmeng.pinduoduo.apm.leak.a.f d = b.b().d();
            if (d != null) {
                try {
                    d.g(b, length, currentTimeMillis);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Detector", "observer startUploadHprof callback error!", e);
                }
            }
            String a2 = com.xunmeng.pinduoduo.apm.common.d.c.a(h, new c.a() { // from class: com.xunmeng.pinduoduo.apm.leak.h.2.1
                public static com.android.efix.a d;

                @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                public void a(String str) {
                    if (com.android.efix.d.c(new Object[]{str}, this, d, false, 3193).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "onstart.");
                }

                @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                public void b(long j, long j2, String str) {
                    if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2), str}, this, d, false, 3209).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "onProgressChange: " + j + "/" + j2);
                }

                @Override // com.xunmeng.pinduoduo.apm.common.d.c.a
                public void c(int i, String str, String str2, String str3) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), str, str2, str3}, this, d, false, 3210).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "onFinish: " + str + ", result: " + str3);
                    if (i != 0) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "filepath: " + str2 + " dumpFilePath: " + h.this.m);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R(str2, h.this.m)) {
                        HashSet hashSet = new HashSet();
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.d);
                        while (V.hasNext()) {
                            hashSet.add(((RefWatcher) V.next()).getTargetName());
                        }
                        h.this.h.i(hashSet, str3, h.this.e);
                        h.this.m = com.pushsdk.a.d;
                    }
                    file.delete();
                }
            }, true, "application/zip");
            if (!TextUtils.isEmpty(a2)) {
                if (b == 1 && length < h.this.j.l()) {
                    h.this.J(a2);
                } else if (b == 2) {
                    String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(name, "_");
                    String str = k[3];
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("FixedCrashIdForManualDump", str)) {
                        h.this.E().m(a2, k[2]);
                    } else {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "tell rhino server rich extra info: " + str);
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hprof_url", a2);
                        com.xunmeng.pinduoduo.apm.common.d.b.e(str, EventType.CRASH, hashMap);
                        try {
                            h.this.j.t(a2);
                        } catch (Exception e2) {
                            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Detector", "uploadOomHprofSuccessCallback error!", e2);
                        }
                    }
                }
            }
            if (d != null) {
                try {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (!TextUtils.isEmpty(a2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    d.h(b, z, a2, length, currentTimeMillis2, currentTimeMillis2 - currentTimeMillis);
                } catch (Exception e3) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Detector", "uploadHprofSuccessCallback error!", e3);
                }
            }
            com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("last_hprof_upload_time", System.currentTimeMillis()).apply();
        }
    };
    public Runnable r = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.3

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6666a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f6666a, false, 3203).f1422a) {
                return;
            }
            if (h.this.i < h.this.h.h()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable createdActivityCount: " + h.this.i + " , return.");
                return;
            }
            h.this.d.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.c);
            while (V.hasNext()) {
                RefWatcher refWatcher = (RefWatcher) V.next();
                if (refWatcher.isTargetLeak()) {
                    h.this.d.add(refWatcher);
                }
            }
            if (h.this.d.isEmpty()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable leaked ref watchers is empty.");
                return;
            }
            String valueOf = String.valueOf(System.currentTimeMillis());
            File a2 = d.a();
            File file = new File(a2, valueOf + ".hprof");
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable dump hprof start");
            long currentTimeMillis = System.currentTimeMillis();
            com.xunmeng.pinduoduo.apm.leak.a.f d = b.b().d();
            if (d != null) {
                try {
                    d.b(1, currentTimeMillis);
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Detector", "observer startDumpHprof callback error!", e);
                }
            }
            try {
                boolean e2 = JavaHeapDumper.e(JavaHeapDumper.DumperType.DUMPER_TYPE_FORK_WAIT, file.getAbsolutePath());
                try {
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (d != null) {
                        d.c(1, currentTimeMillis2, currentTimeMillis2 - currentTimeMillis, e2);
                    }
                } catch (Exception e3) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Leak.Detector", "observer finishDumpHprof callback error!", e3);
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable dump hprof finish, res: " + e2);
                if (!e2) {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                        file.delete();
                    }
                    h.L(h.this);
                    if (h.this.n >= 3) {
                        h.this.c.clear();
                        h.this.n = 0;
                        com.xunmeng.pinduoduo.apm.common.b.g("Papm.Leak.Detector", "dump hprof failed too many times, stop dump!");
                        return;
                    }
                    return;
                }
                h.this.c.clear();
                h.this.n = 0;
                h hVar = h.this;
                f fVar = new f(file, hVar.H(hVar.d));
                fVar.b(1);
                h.this.m = a.e(fVar, valueOf);
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable dump hprof data error: " + th);
            }
        }
    };
    public Runnable s = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.4

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6667a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f6667a, false, 3190).f1422a) {
                return;
            }
            i.a().b(h.this.c, h.this.j);
        }
    };

    private void R() {
        if (com.android.efix.d.c(new Object[0], this, f6659a, false, 3234).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.c.h().B(new com.xunmeng.pinduoduo.apm.common.b.a() { // from class: com.xunmeng.pinduoduo.apm.leak.h.12
            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle bundle) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "onActivityCreate: " + activity);
                h.K(h.this, 1);
                h.this.z(activity);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onActivityDestroy. name:" + activity);
                h.t().x(activity);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                h.this.l = SystemClock.elapsedRealtime();
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (SystemClock.elapsedRealtime() - h.this.l > 30000) {
                    h.this.g.post("LeakDetector#check2Upload", h.this.p);
                }
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                if (!com.xunmeng.pinduoduo.apm.common.c.h().H()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "onActivityStopped remove uploadHprofRunnable.");
                    h.this.g.removeCallbacks(h.this.q);
                }
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                com.xunmeng.pinduoduo.apm.common.b.b.g(this, activity, bundle);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                com.xunmeng.pinduoduo.apm.common.b.b.d(this, activity);
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.a, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                com.xunmeng.pinduoduo.apm.common.b.b.b(this, activity);
            }
        });
    }

    private String S() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6659a, false, 3241);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.apm.common.utils.g.f(ExtraInfo.a.a().b(3).c("LEAK").f(com.xunmeng.pinduoduo.apm.common.c.h().o().Y() / 1000).g(com.xunmeng.pinduoduo.apm.common.protocol.a.a().e()).h());
    }

    private void T() {
        if (com.android.efix.d.c(new Object[0], this, f6659a, false, 3243).f1422a) {
            return;
        }
        this.f = this.j.j();
    }

    private static Map<String, String> U(Set<com.xunmeng.pinduoduo.apm.leak.a.a> set) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{set}, null, f6659a, true, 3254);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (set == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        synchronized (set) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(set));
            while (V.hasNext()) {
                Map<String, String> b = ((com.xunmeng.pinduoduo.apm.leak.a.a) V.next()).b();
                if (b != null && !b.isEmpty()) {
                    hashMap.putAll(b);
                }
            }
        }
        return hashMap;
    }

    private static JSONObject V(Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, null, f6659a, true, 3258);
        if (c.f1422a) {
            return (JSONObject) c.b;
        }
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Leak.Detector", com.pushsdk.a.d, e);
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f6659a, true, 3227);
        if (c.f1422a) {
            return (h) c.b;
        }
        if (M == null) {
            synchronized (h.class) {
                if (M == null) {
                    M = new h();
                }
            }
        }
        return M;
    }

    public void A(final q qVar) {
        if (com.android.efix.d.c(new Object[]{qVar}, this, f6659a, false, 3239).f1422a || !E().q() || qVar == null) {
            return;
        }
        new ViewModelProvider(qVar, new ViewModelProvider.b() { // from class: com.xunmeng.pinduoduo.apm.leak.h.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6669a;

            @Override // android.arch.lifecycle.ViewModelProvider.b
            public <T extends ViewModel> T b(Class<T> cls) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{cls}, this, f6669a, false, 3192);
                if (c.f1422a) {
                    return (T) c.b;
                }
                return new ViewModelWatcher(qVar);
            }
        }).get(ViewModelWatcher.class);
    }

    public void B(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f6659a, false, 3240).f1422a && view != null && E().r()) {
            x(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(com.xunmeng.pinduoduo.apm.leak.a.e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f6659a, false, 3246).f1422a) {
            return;
        }
        if (this.N) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector is running.");
            return;
        }
        this.j = eVar;
        this.N = true;
        this.Q = com.xunmeng.pinduoduo.apm.common.c.h().o();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector start.");
        if (!this.Q.g()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "is not release, return.");
        } else if (!this.h.a()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "ab switch is false, return.");
        } else if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "is not main process, return.");
        } else {
            this.P = this.h.d();
            JavaHeapDumper.d(eVar.f());
            this.g = PapmThreadPool.b().i(PapmThreadPool.b().k(PapmThreadPool.PapmThreadBiz.Leak).getLooper());
            this.b = eVar.o();
            T();
            R();
            this.g.post("LeakDetector#leakDetect0", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6670a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f6670a, false, 3194).f1422a) {
                        return;
                    }
                    a.f();
                    d.b();
                    a.d();
                    a.g();
                }
            });
            this.g.post("LeakDetector#leakDetect1", this.o);
            this.O = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void G(com.xunmeng.pinduoduo.apm.leak.a.a aVar) {
        if (com.android.efix.d.c(new Object[]{aVar}, this, f6659a, false, 3249).f1422a) {
            return;
        }
        synchronized (this.e) {
            this.e.add(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<RefWatcher> I() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6659a, false, 3269);
        if (c.f1422a) {
            return (List) c.b;
        }
        final ArrayList arrayList = new ArrayList();
        PddHandler pddHandler = this.g;
        if (pddHandler == null) {
            return arrayList;
        }
        pddHandler.post("LeakDetector#syncGetLeakedRefWatchers", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.9

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6671a;

            @Override // java.lang.Runnable
            public void run() {
                if (com.android.efix.d.c(new Object[0], this, f6671a, false, 3200).f1422a) {
                    return;
                }
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.c);
                while (V.hasNext()) {
                    RefWatcher refWatcher = (RefWatcher) V.next();
                    if (refWatcher != null && refWatcher.isTargetLeak()) {
                        arrayList.add(refWatcher);
                    }
                }
                synchronized (arrayList) {
                    arrayList.notify();
                }
            }
        });
        synchronized (arrayList) {
            try {
                arrayList.wait();
            } catch (InterruptedException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return arrayList;
    }

    public void J(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f6659a, false, 3273).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "tell server leak file url.");
        if (E().p()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "fileUrl", str);
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "reportTime", String.valueOf(this.Q.Y() / 1000));
            this.h.j(10251L, hashMap, null, true);
            return;
        }
        String f = com.xunmeng.pinduoduo.apm.common.utils.g.f(BaseReportInfo.a.b().d(com.xunmeng.pinduoduo.apm.common.utils.g.f(new LeakPayload(str))).c("MEMORY_LEAK").e(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d)).f());
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "tellLeakServerFileUrl content is : " + f);
        if (TextUtils.isEmpty(f)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.d.b.d(f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6659a, false, 3228);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("last_hprof_upload_time", 0L);
    }

    public boolean v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6659a, false, 3229);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.P) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable not good device return.");
            return false;
        } else if (Build.VERSION.SDK_INT < 26) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable sdk version < 26, return.");
            return false;
        } else {
            String k = this.Q.k();
            if (!TextUtils.isEmpty(k) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", k)) {
                if (!this.h.b()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable not needDumpHprof return.");
                    return false;
                } else if (!this.h.f()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable not beyond dump interval return.");
                    return false;
                } else if (!this.h.g()) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable not has enough storage space return.");
                    return false;
                } else {
                    return true;
                }
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable userId == 0 return.");
            return false;
        }
    }

    public boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f6659a, false, 3230);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        String k = this.Q.k();
        if (!TextUtils.isEmpty(k) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0", k)) {
            if (!F().e()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "uploadHprofRunnable not needUploadHprof");
                return false;
            }
            return true;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "dumpHprofRunnable userId == 0 return.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> void x(final T t) {
        if (com.android.efix.d.c(new Object[]{t}, this, f6659a, false, 3231).f1422a) {
            return;
        }
        if (!this.N) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector not running, return.");
        } else {
            this.g.post("LeakDetector#leakWatch", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.10
                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector watchObject: " + t.toString());
                    if (h.this.f.contains(t.getClass().getName())) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector watchObject in black list, not monitor.");
                        return;
                    }
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.c);
                    while (true) {
                        if (V.hasNext()) {
                            if (((RefWatcher) V.next()).getTarget().get() == t) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (z) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Leak.Detector", "leak detector watchObject duplicate, not monitor.");
                    } else {
                        h.this.c.add(new RefWatcher(t));
                    }
                }
            });
        }
    }

    <T> void y(final T t) {
        if (com.android.efix.d.c(new Object[]{t}, this, f6659a, false, 3233).f1422a) {
            return;
        }
        this.g.post("LeakDetector#leakUnwatch", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.leak.h.11
            @Override // java.lang.Runnable
            public void run() {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(h.this.c);
                while (V.hasNext()) {
                    if (((RefWatcher) V.next()).getTarget().get() == t) {
                        V.remove();
                    }
                }
            }
        });
    }

    public void z(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, f6659a, false, 3236).f1422a) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            activity.getFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.xunmeng.pinduoduo.apm.leak.h.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6668a;

                @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
                public void onFragmentAttached(FragmentManager fragmentManager, Fragment fragment, Context context) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment, context}, this, f6668a, false, 3191).f1422a) {
                        return;
                    }
                    super.onFragmentAttached(fragmentManager, fragment, context);
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentAttached");
                    h.this.y(fragment);
                }

                @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
                public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment}, this, f6668a, false, 3202).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentDestroyed");
                    h.this.x(fragment);
                }

                @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
                public void onFragmentViewCreated(FragmentManager fragmentManager, Fragment fragment, View view, Bundle bundle) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment, view, bundle}, this, f6668a, false, 3196).f1422a) {
                        return;
                    }
                    super.onFragmentViewCreated(fragmentManager, fragment, view, bundle);
                    h.this.y(view);
                }

                @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
                public void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment}, this, f6668a, false, 3198).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentViewDestroyed");
                    View view = fragment.getView();
                    h.this.B(view);
                    if (view != null) {
                        h.this.h.l(view, fragment.getClass().getSimpleName());
                        h.this.h.m(view, fragment.getClass().getSimpleName());
                    }
                }
            }, true);
        }
        if (activity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            A(fragmentActivity);
            fragmentActivity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.b() { // from class: com.xunmeng.pinduoduo.apm.leak.h.6
                public static com.android.efix.a o;

                @Override // android.support.v4.app.FragmentManager.b
                public void b(android.support.v4.app.FragmentManager fragmentManager, android.support.v4.app.Fragment fragment) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment}, this, o, false, 3207).f1422a) {
                        return;
                    }
                    super.b(fragmentManager, fragment);
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentDestroyed");
                    h.this.x(fragment);
                }

                @Override // android.support.v4.app.FragmentManager.b
                public void f(android.support.v4.app.FragmentManager fragmentManager, android.support.v4.app.Fragment fragment, Context context) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment, context}, this, o, false, 3195).f1422a) {
                        return;
                    }
                    super.f(fragmentManager, fragment, context);
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentAttached");
                    h.this.y(fragment);
                }

                @Override // android.support.v4.app.FragmentManager.b
                public void i(android.support.v4.app.FragmentManager fragmentManager, android.support.v4.app.Fragment fragment, View view, Bundle bundle) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment, view, bundle}, this, o, false, 3201).f1422a) {
                        return;
                    }
                    super.i(fragmentManager, fragment, view, bundle);
                    h.this.y(view);
                    h.this.A(fragment);
                }

                @Override // android.support.v4.app.FragmentManager.b
                public void m(android.support.v4.app.FragmentManager fragmentManager, android.support.v4.app.Fragment fragment) {
                    if (com.android.efix.d.c(new Object[]{fragmentManager, fragment}, this, o, false, 3206).f1422a) {
                        return;
                    }
                    super.m(fragmentManager, fragment);
                    com.xunmeng.pinduoduo.apm.common.b.a("Papm.Leak.Detector", "onFragmentViewDestroyed");
                    View view = fragment.getView();
                    h.this.B(view);
                    if (view != null) {
                        h.this.h.l(view, fragment.getClass().getSimpleName());
                        h.this.h.m(view, fragment.getClass().getSimpleName());
                    }
                }
            }, true);
        }
    }

    static /* synthetic */ int K(h hVar, int i) {
        int i2 = hVar.i + i;
        hVar.i = i2;
        return i2;
    }

    static /* synthetic */ int L(h hVar) {
        int i = hVar.n;
        hVar.n = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> H(List<RefWatcher> list) {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f6659a, false, 3262);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "extraInfo", S());
        Map U = U(this.e);
        if (U == null) {
            U = new HashMap();
        }
        Map<String, String> t = this.Q.t();
        if (t != null && !t.isEmpty()) {
            U.putAll(t);
        }
        Map<String, String> n = E().n();
        if (n != null && !n.isEmpty()) {
            U.putAll(n);
        }
        Map<String, String> l = com.xunmeng.pinduoduo.apm.common.c.h().l();
        if (l != null && !l.isEmpty()) {
            U.putAll(l);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(U, "from_auto_test", String.valueOf(this.Q.j()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "otherData", V(U).toString());
        String s = com.xunmeng.pinduoduo.apm.common.c.h().o().s();
        if (!TextUtils.isEmpty(s)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pageLog", s);
            } catch (JSONException e) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Leak.Detector", "JsonFormat error.", e);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pageLog", jSONObject.toString());
        }
        if (list.isEmpty()) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hasLeak", str);
        List<Map<String, String>> u = this.Q.u();
        if (u != null && com.xunmeng.pinduoduo.aop_defensor.l.u(u) != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pageStack", com.xunmeng.pinduoduo.apm.common.utils.g.f6563a.toJson(u));
        }
        return hashMap;
    }

    private h() {
        com.xunmeng.pinduoduo.apm.leak.a.c kVar;
        boolean z = false;
        z = (com.xunmeng.pinduoduo.apm.common.protocol.a.a().j() || com.xunmeng.pinduoduo.apm.common.c.h().o().h()) ? true : true;
        this.k = z;
        if (z) {
            kVar = new c();
        } else {
            kVar = new k();
        }
        this.h = kVar;
    }

    public boolean C() {
        return this.O;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.apm.leak.a.e E() {
        return this.j;
    }

    com.xunmeng.pinduoduo.apm.leak.a.c F() {
        return this.h;
    }
}
