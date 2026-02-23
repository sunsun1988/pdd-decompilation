package com.xunmeng.pinduoduo.arch.vita;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.ac;
import com.xunmeng.pinduoduo.arch.vita.model.ComponentData;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class k {
    private static volatile k T;
    private static Class<? extends h> U;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void a(String str, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4);

        void b(long j, Map<String, String> map, Map<String, String> map2, Map<String, Float> map3, Map<String, Long> map4);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface b {
        @Deprecated
        void c(Set<String> set, @Deprecated boolean z);

        @Deprecated
        void d(List<String> list, @Deprecated boolean z);

        void e(String str, String str2, String str3);

        void f(String str);

        void g(Set<String> set);

        void h(List<String> list);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface c {
        void a(List<String> list, boolean z, IFetcherListener.b bVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface d {
        void a(int i, String str);
    }

    @Deprecated
    public final boolean A(String str) {
        return B(str, null);
    }

    public abstract void E(String str, String str2, String str3);

    @Deprecated
    public abstract String F(String str);

    @Deprecated
    public abstract String[] G(String str) throws IOException;

    public abstract void b();

    public abstract void f(List<com.xunmeng.pinduoduo.arch.vita.model.a> list);

    public abstract void g(d dVar, boolean z);

    public abstract void h(String... strArr);

    public abstract void i(String... strArr);

    public abstract Set<String> j();

    public abstract void k(List<String> list);

    public abstract void l(List<String> list, IFetcherListener iFetcherListener);

    public abstract void m(List<String> list, IFetcherListener iFetcherListener, boolean z);

    public abstract void n(List<String> list, String str, IFetcherListener iFetcherListener, boolean z);

    public abstract void o(List<String> list, String str, IFetcherListener iFetcherListener, boolean z, boolean z2);

    public abstract com.xunmeng.pinduoduo.arch.vita.inner.h p();

    @Deprecated
    public abstract void q(b bVar);

    public abstract void r(c cVar);

    public abstract void t(long j);

    public abstract void u();

    public abstract List<LocalComponentInfo> v();

    public abstract ac.a w();

    public abstract com.xunmeng.pinduoduo.arch.vita.fs.d.a x(String str);

    public final boolean y(String str) {
        return B(str, null);
    }

    public abstract int z(String str, String str2, String str3);

    private static void V() {
        U = com.xunmeng.pinduoduo.vita.adapter.b.a.class;
    }

    public static k a() {
        if (T != null) {
            return T;
        }
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        synchronized (k.class) {
            if (T != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072sN", "0");
                return T;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sO\u0005\u0007%s", "0", Thread.currentThread().getName());
            Class<? extends h> cls = U;
            if (cls != null) {
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072td\u0005\u0007%s", "0", cls.getName());
                    h newInstance = U.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    k c2 = newInstance.c(newInstance);
                    c2.c();
                    newInstance.r(c2);
                    c2.b();
                    T = c2;
                } catch (Exception e) {
                    Logger.e("Vita.VitaManager", "VitaManager#newInstance fails", e);
                }
            }
            if (T == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072tj", "0");
                com.xunmeng.pinduoduo.arch.vita.d.f.a("DummyVitaManager");
                return new aj(new ad());
            }
            com.xunmeng.pinduoduo.arch.vita.b.a.D().b(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tH\u0005\u0007%d", "0", Long.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.D().a()));
            return T;
        }
    }

    public ComponentData H(String str) {
        return new ComponentData();
    }

    public List<String> J(String str) {
        return new ArrayList();
    }

    public k(h hVar) {
        com.xunmeng.pinduoduo.arch.vita.b.a.a(hVar);
        com.xunmeng.pinduoduo.arch.vita.b.a.l(this);
        W();
    }

    @Deprecated
    public final boolean B(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().p().a(str).d();
    }

    public final String C(String str) {
        g e = e();
        if (!TextUtils.isEmpty(e.f(str))) {
            String h = e.h(str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uk\u0005\u0007%s\u0005\u0007%s", "0", h, str);
            return h;
        }
        LocalComponentInfo b2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().g().b(str);
        if (b2 == null) {
            return "0.0.0";
        }
        if (com.xunmeng.pinduoduo.arch.vita.b.a.d().k().a(b2.getCompId(), b2.getCompVersion())) {
            return b2.getCompVersion();
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072ul\u0005\u0007%s\u0005\u0007%s", "0", b2.getCompId(), b2.getCompVersion());
        return "0.0.0";
    }

    public final boolean D(String str) {
        String C = C(str);
        if (!com.xunmeng.pinduoduo.util.ac.d(C) && !com.xunmeng.pinduoduo.aop_defensor.l.R("0.0.0", C)) {
            return true;
        }
        return false;
    }

    protected void c() {
        com.xunmeng.pinduoduo.arch.vita.b.a.d().z().g();
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "VitaManagerImpl#processHomeLaterBackup", new Runnable(this) { // from class: com.xunmeng.pinduoduo.arch.vita.l

            /* renamed from: a  reason: collision with root package name */
            private final k f8571a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8571a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8571a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void d() {
        an b2 = com.xunmeng.pinduoduo.arch.vita.b.a.d().b();
        if (com.xunmeng.pinduoduo.arch.vita.utils.w.c()) {
            com.xunmeng.pinduoduo.arch.vita.b.a.d().s();
        }
        if (com.xunmeng.pinduoduo.arch.vita.utils.z.b()) {
            b2.a();
            com.xunmeng.pinduoduo.arch.vita.b.a.d().o().a();
            com.xunmeng.pinduoduo.arch.vita.b.a.d().q().a();
            if (com.xunmeng.pinduoduo.arch.vita.utils.w.e()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072tO", "0");
                HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("VitaManager#delayVitaClean", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.k.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.arch.vita.b.a.d().x().a(null);
                    }
                }, 30000L);
            }
            if (com.xunmeng.pinduoduo.arch.vita.b.a.b().u()) {
                HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("VitaManager#delayVitaMigrate", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.k.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.arch.vita.b.a.d().z().i();
                    }
                }, 15000L);
            }
            if (com.xunmeng.pinduoduo.arch.vita.b.a.b().v()) {
                HandlerBuilder.shareHandler(ThreadBiz.BS).postDelayed("VitaManager#delayVitaGc", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.k.3
                    @Override // java.lang.Runnable
                    public void run() {
                        boolean z;
                        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.arch.vita.b.a.d().t().getLong("last_gc_time", 0L) > 86400000) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sE", "0");
                        } else if (com.xunmeng.pinduoduo.arch.vita.b.a.d().j().b()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sF", "0");
                        } else {
                            com.xunmeng.pinduoduo.arch.vita.b.a.d().p().b();
                            com.xunmeng.pinduoduo.arch.vita.b.a.d().t().putLong("last_gc_time", System.currentTimeMillis());
                        }
                    }
                }, 25000L);
            }
        }
    }

    public final g e() {
        return com.xunmeng.pinduoduo.arch.vita.b.a.d().f();
    }

    public final void s(Map<String, String> map) {
        com.xunmeng.pinduoduo.arch.vita.b.a.d().i().a(map);
    }

    public String L(String str, String str2, boolean z) {
        return com.pushsdk.a.d;
    }

    public boolean I(String str, String str2) {
        return false;
    }

    public String K(String str, String str2) {
        return com.pushsdk.a.d;
    }

    @Deprecated
    public boolean M(String str, String str2) {
        return false;
    }

    @Deprecated
    public boolean P(String str, String str2) {
        return false;
    }

    public void S(int i, com.xunmeng.pinduoduo.arch.vita.a aVar) {
    }

    static {
        V();
    }

    private void W() {
    }

    @Deprecated
    public boolean N(String str) {
        return false;
    }

    @Deprecated
    public boolean O(String str) {
        return false;
    }

    @Deprecated
    public String Q(String str) {
        return null;
    }

    @Deprecated
    public String R(String str) {
        return null;
    }
}
