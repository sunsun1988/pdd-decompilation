package com.xunmeng.pinduoduo.c_pnet;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.PnetLogic;
import com.xunmeng.basiccomponent.pnet.jni.struct.StNovaConfig;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private static final Object e = new Object();
    private static final AtomicBoolean f = new AtomicBoolean(false);
    private static final Set<a> g = new HashSet();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void b();
    }

    public static void a(final a aVar) {
        if (aVar == null) {
            return;
        }
        synchronized (e) {
            if (com.xunmeng.basiccomponent.pnet.c.f2470a) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#onInitCompleted1", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            } else {
                g.add(aVar);
            }
        }
    }

    public static void b() {
        if (f.compareAndSet(false, true)) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#asyncInit", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (com.aimi.android.common.util.k.s(NewBaseApplication.c(), "pnet", true)) {
                            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#asyncInit1", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.2.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pk", "0");
                                    g.d(1);
                                }
                            });
                        } else {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add("pnet");
                            com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.c_pnet.g.2.2
                                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                                public void onFailed(String str, String str2) {
                                    Object[] objArr = new Object[2];
                                    objArr[0] = str;
                                    if (str2 == null) {
                                        str2 = com.pushsdk.a.d;
                                    }
                                    objArr[1] = str2;
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072Pr\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                                }

                                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                                public void onReady(String str) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pg\u0005\u0007%s", "0", str);
                                    ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#asyncInit2", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.2.2.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            g.d(2);
                                        }
                                    });
                                }

                                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                                public void onLocalSoCheckEnd(boolean z, List list) {
                                    v.a(this, z, list);
                                }
                            });
                        }
                    } catch (Throwable th) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072OG\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
                    }
                }
            });
        }
    }

    public static synchronized void d(int i) {
        long j;
        synchronized (g.class) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072OL\u0005\u0007%d", "0", Integer.valueOf(i));
            if (com.xunmeng.basiccomponent.pnet.c.f2470a) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072OM", "0");
                return;
            }
            String g2 = com.aimi.android.common.util.k.g("titan");
            PnetNovaConfig c = n.b().c();
            long j2 = 500;
            if (c != null) {
                j = c.gslbTimeout;
            } else {
                j = 500;
            }
            if (c != null) {
                j2 = c.httpdnsTimeout;
            }
            long j3 = j2;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            StNovaConfig stNovaConfig = null;
            if (!TextUtils.isEmpty(g2)) {
                stNovaConfig = new StNovaConfig(g2, j, j3);
                com.xunmeng.basiccomponent.pnet.c.d(l.g(), stNovaConfig);
            } else {
                com.xunmeng.basiccomponent.pnet.c.d(l.g(), null);
                ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#onCreate", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add("titan");
                        com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.c_pnet.g.3.1
                            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                            public void onFailed(String str, String str2) {
                                Object[] objArr = new Object[2];
                                objArr[0] = str;
                                if (str2 == null) {
                                    str2 = com.pushsdk.a.d;
                                }
                                objArr[1] = str2;
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00072Pd\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                            }

                            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                            public void onReady(String str) {
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pc\u0005\u0007%s", "0", str);
                                ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#asyncInit2", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.3.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        long j4;
                                        long j5;
                                        String g3 = com.aimi.android.common.util.k.g("titan");
                                        PnetNovaConfig c2 = n.b().c();
                                        if (c2 != null) {
                                            j4 = c2.gslbTimeout;
                                        } else {
                                            j4 = 500;
                                        }
                                        if (c2 != null) {
                                            j5 = c2.httpdnsTimeout;
                                        } else {
                                            j5 = 500;
                                        }
                                        PnetLogic.SetNovaConfig(new StNovaConfig(g3, j4, j5), true);
                                    }
                                });
                            }

                            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                            public void onLocalSoCheckEnd(boolean z, List list) {
                                v.a(this, z, list);
                            }
                        });
                    }
                });
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pe\u0005\u0007%s\u0005\u0007%s", "0", stNovaConfig, Integer.valueOf(i));
            long elapsedRealtime3 = SystemClock.elapsedRealtime();
            if (com.xunmeng.basiccomponent.pnet.c.f2470a) {
                h();
                synchronized (e) {
                    for (final a aVar : g) {
                        if (aVar != null) {
                            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "PnetHelper#onInitCompleted2", new Runnable() { // from class: com.xunmeng.pinduoduo.c_pnet.g.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    a.this.b();
                                }
                            });
                        }
                    }
                    g.clear();
                }
            }
            long elapsedRealtime4 = SystemClock.elapsedRealtime();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, String.valueOf(i));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "init_result", String.valueOf(com.xunmeng.basiccomponent.pnet.c.f2470a));
            HashMap hashMap2 = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "init_total_cost", Long.valueOf(elapsedRealtime4 - elapsedRealtime));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "init_before_cost", Long.valueOf(elapsedRealtime2 - elapsedRealtime));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "init_core_cost", Long.valueOf(elapsedRealtime3 - elapsedRealtime2));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "init_after_cost", Long.valueOf(elapsedRealtime4 - elapsedRealtime3));
            ITracker.PMMReport().customReport(new c.a().q(91449L).l(new HashMap()).o(hashMap2).n(hashMap).v());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pf\u0005\u0007%s", "0", hashMap2.toString());
        }
    }

    public static boolean c() {
        if (!com.aimi.android.common.util.k.s(NewBaseApplication.c(), "pnet", true)) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072OK", "0");
            b();
            return false;
        }
        d(3);
        return com.xunmeng.basiccomponent.pnet.c.f2470a;
    }

    private static void h() {
        PnetLogic.SetHeaderLogBlackList(m.b().c());
    }
}
