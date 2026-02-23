package com.xunmeng.pinduoduo.longlink;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.thread.ThreadRegistry;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class TitanInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static Context f17209a;
    public static long b;
    private static final AtomicBoolean e = new AtomicBoolean(false);
    public static String c = "privacy_dialog_finish";
    private static MessageReceiver f = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (message0 != null && com.xunmeng.pinduoduo.aop_defensor.l.R(TitanInitTask.c, message0.name)) {
                TitanInitTask.d(TitanInitTask.f17209a, 100);
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.longlink.TitanInitTask$7  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass7 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f17215a;
        final /* synthetic */ com.xunmeng.basiccomponent.titan.j b;
        final /* synthetic */ int c;
        final /* synthetic */ Context d;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f17215a, false, 22248).f1422a) {
                return;
            }
            this.b.f = SystemClock.elapsedRealtime();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073RF\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(System.currentTimeMillis() - TitanInitTask.b), Boolean.valueOf(com.aimi.android.common.build.a.q), Integer.valueOf(this.c));
            long currentTimeMillis = System.currentTimeMillis();
            if (com.aimi.android.common.build.b.k()) {
                com.xunmeng.basiccomponent.titan.jni.a.c = com.xunmeng.pinduoduo.longlink.a.a.c();
            } else {
                com.xunmeng.basiccomponent.titan.jni.a.c = com.xunmeng.pinduoduo.longlink.a.a.c();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073S7\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.basiccomponent.titan.jni.a.c));
            }
            if (com.aimi.android.common.build.b.i()) {
                b.k();
            }
            if (com.aimi.android.common.util.k.s(this.d, "titan", true)) {
                this.b.g = true;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sy", "0");
                b.g(this.d);
            } else {
                this.b.g = false;
                final long elapsedRealtime = SystemClock.elapsedRealtime();
                ArrayList arrayList = new ArrayList();
                arrayList.add("titan");
                com.xunmeng.pinduoduo.dynamic_so.d.k(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.7.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str, final String str2) {
                        long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00073RD\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(elapsedRealtime2), str, str2);
                        final HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isSuccess", "false");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "libName", str);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "commitId", com.aimi.android.common.build.a.o);
                        HashMap hashMap2 = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "errorMsg", str2);
                        final String o = com.xunmeng.pinduoduo.sensitive_api.j.c.o(PddActivityThread.getApplication(), "com.xunmeng.pinduoduo.longlink.TitanInitTask");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "androidId", o);
                        HashMap hashMap3 = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, Consts.DURATION, Long.valueOf(elapsedRealtime2));
                        ITracker.cmtKV().E(11059L, hashMap, hashMap2, hashMap3);
                        HandlerBuilder.shareHandler(ThreadBiz.Network).postDelayed("TitanInitTask#checkAndFetchSo-onFailed", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.7.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Rv", "0");
                                if (!TextUtils.isEmpty(o)) {
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "commitId", com.aimi.android.common.build.a.o);
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "errorMsg", str2);
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "androidId", o);
                                    if (com.xunmeng.pinduoduo.e.e.a("ab_enable_add_extra_fileds_for_fujianso", true, true)) {
                                        long[] t = StorageApi.t();
                                        if (t != null && t.length >= 2) {
                                            Map map = hashMap;
                                            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "memInfo", com.xunmeng.pinduoduo.aop_defensor.l.c(t, 0) + "," + com.xunmeng.pinduoduo.aop_defensor.l.c(t, 1));
                                        }
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isforeground", String.valueOf(com.xunmeng.pinduoduo.app_status.c.a()));
                                    }
                                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "reportErrorTime", String.valueOf(System.currentTimeMillis()));
                                }
                                ITracker.error().e(30097).d(1).g(hashMap).l();
                            }
                        }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(final String str) {
                        final long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073RC\u0005\u0007%s", "0", str);
                        ThreadPool.getInstance().computeTask(ThreadBiz.Network, "TitanInitTask#checkAndFetchSo-ready", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.7.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                long elapsedRealtime3 = SystemClock.elapsedRealtime() - elapsedRealtime;
                                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rw\u0005\u0007%d", "0", Long.valueOf(elapsedRealtime3));
                                b.g(AnonymousClass7.this.d);
                                HashMap hashMap = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "libName", str);
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "isSuccess", "true");
                                HashMap hashMap2 = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, Consts.DURATION, Long.valueOf(elapsedRealtime3));
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "checkAndFetchSoDuration", Long.valueOf(elapsedRealtime2));
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "commitId", com.aimi.android.common.build.a.o);
                                HashMap hashMap3 = new HashMap();
                                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "androidId", com.xunmeng.pinduoduo.sensitive_api.j.c.o(PddActivityThread.getApplication(), "com.xunmeng.pinduoduo.longlink.TitanInitTask"));
                                ITracker.cmtKV().E(11059L, hashMap, hashMap3, hashMap2);
                            }
                        });
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                }, "titan", false, com.aimi.android.common.build.a.s);
            }
            if (com.xunmeng.pinduoduo.bridge.a.e()) {
                String w = com.xunmeng.pinduoduo.bridge.a.w("network_test.long_link_ip");
                int z = com.xunmeng.pinduoduo.bridge.a.z("network_test.long_link_port");
                if (z <= 0) {
                    PLog.logW(com.pushsdk.a.d, "\u0005\u00073Sz\u0005\u0007%d", "0", Integer.valueOf(z));
                    z = 80;
                }
                if (!TextUtils.isEmpty(w)) {
                    com.xunmeng.basiccomponent.titan.i.S(w, new int[]{z});
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073SA\u0005\u0007%s\u0005\u0007%d", "0", w, Integer.valueOf(z));
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073SB\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (TextUtils.equals(PddActivityThread.currentProcessName(), com.xunmeng.pinduoduo.aop_defensor.l.F(this.d))) {
                boolean isTrue = AbTest.isTrue("ab_probe_service_enabled_5190", true);
                PLog.logI("TitanInitTask", "isProbeEnabled:" + isTrue, "0");
                if (isTrue) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add("probe");
                    com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList2, new d.a() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.7.2
                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onFailed(String str, String str2) {
                            PLog.logI("TitanInitTask", "probe load failed:" + str2, "0");
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onReady(String str) {
                            try {
                                com.aimi.android.common.util.k.n(AnonymousClass7.this.d, "probe");
                                com.xunmeng.basiccomponent.titan.jni.a.e(AnonymousClass7.this.d, null);
                                com.xunmeng.pinduoduo.app_status.c.b(new com.xunmeng.pinduoduo.app_status.f() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.7.2.1
                                    @Override // com.xunmeng.pinduoduo.app_status.f
                                    public void b(boolean z2) {
                                        com.xunmeng.basiccomponent.probe.b.b().c(1, new com.xunmeng.pinduoduo.ap.a(), z2);
                                    }
                                });
                            } catch (Throwable th) {
                                PLog.logI("TitanInitTask", "init so error:" + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
                            }
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onLocalSoCheckEnd(boolean z2, List list) {
                            v.a(this, z2, list);
                        }
                    });
                }
            }
            if (this.c == 4) {
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cost", String.valueOf(System.currentTimeMillis() - TitanInitTask.b));
                ITracker.cmtKV().K(10527L, hashMap);
            }
        }

        AnonymousClass7(com.xunmeng.basiccomponent.titan.j jVar, int i, Context context) {
            this.b = jVar;
            this.c = i;
            this.d = context;
        }
    }

    public static void d(Context context, int i) {
        if (e.compareAndSet(false, true)) {
            com.xunmeng.basiccomponent.titan.j jVar = com.xunmeng.basiccomponent.titan.k.f2546a;
            jVar.e = SystemClock.elapsedRealtime();
            jVar.d = i;
            ThreadPool.getInstance().computeTask(ThreadBiz.Network, "TitanInitTask#doTitanInitLogic", new AnonymousClass7(jVar, i, context));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073RJ\u0005\u0007%d", "0", Integer.valueOf(i));
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        boolean z;
        com.xunmeng.basiccomponent.titan.j jVar = com.xunmeng.basiccomponent.titan.k.f2546a;
        boolean z2 = com.aimi.android.common.build.a.r;
        jVar.f2541a = SystemClock.elapsedRealtime();
        jVar.b = z2;
        b = System.currentTimeMillis();
        f17209a = context;
        if (com.xunmeng.pinduoduo.bridge.a.f()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Rd\u0005\u0007%s\u0005\u0007%s", "0", com.xunmeng.pinduoduo.bridge.a.p(), com.xunmeng.pinduoduo.bridge.a.q());
            b.r(p.g(com.xunmeng.pinduoduo.bridge.a.q()));
        }
        b.d();
        b.j();
        final boolean i = com.aimi.android.common.build.b.i();
        final boolean k = com.aimi.android.common.build.b.k();
        if (i) {
            ThreadPool.getInstance().singleTask(ThreadBiz.Network, "TitanInitTask#recordTitanInitTaskStart", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.2
                @Override // java.lang.Runnable
                public void run() {
                    ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).postDelayed("TitanInitMonitor#recordTitanInitTaskStart", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.h(true);
                        }
                    }, 300000L);
                }
            });
        }
        if (i || k) {
            ThreadPool.getInstance().ioTask(ThreadBiz.Network, "TitanInitTask#recordTitanInitTaskStart", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ThreadRegistry.createCustomThread();
                        com.xunmeng.pinduoduo.basekit.http.dns.c.b.b();
                        c.c();
                        if (i) {
                            com.xunmeng.basiccomponent.titan.client.b.F();
                        }
                        if (k) {
                            com.xunmeng.basiccomponent.titan.i.L().k().c();
                            com.xunmeng.basiccomponent.titan.i.L().k().b();
                            if ("true".equals(com.xunmeng.pinduoduo.e.i.b("ab_enable_preload_MultiActiveAdapter", "false"))) {
                                com.aimi.android.common.http.f.f();
                            }
                        }
                    } catch (Throwable th) {
                        Logger.logE("TitanInitTask", "occur:e" + com.xunmeng.pinduoduo.aop_defensor.l.r(th), "0");
                    }
                }
            });
        }
        if (z2) {
            MessageCenter.getInstance().register(f, c);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073RB", "0");
            z = com.xunmeng.pinduoduo.market_activity_service.a.a();
        } else {
            z = true;
        }
        if (z && i && com.xunmeng.pinduoduo.e.e.a("ab_enable_delay_titan_feature_init_5260", false, true)) {
            jVar.c = true;
            com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.c(new com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.4
                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void a(boolean z3) {
                    if (TitanInitTask.f17209a != null) {
                        TitanInitTask.d(TitanInitTask.f17209a, 2);
                    }
                }
            });
            ThreadPool.getInstance().singleTask(ThreadBiz.Network, "TitanInitTask#doTitanInitLogic_titan", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.5
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    Application application = PddActivityThread.getApplication();
                    if (n.d(application, com.aimi.android.common.build.a.b + ":titan")) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Rc\u0005\u0007%d", "0", Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                        TitanInitTask.d(context, 3);
                    }
                }
            });
            HandlerBuilder.shareHandler(ThreadBiz.Network).postDelayed("TitanInitTask#run", new Runnable() { // from class: com.xunmeng.pinduoduo.longlink.TitanInitTask.6
                @Override // java.lang.Runnable
                public void run() {
                    TitanInitTask.d(context, 4);
                }
            }, VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT);
        } else if (z2) {
            if (z || AbTest.isTrue("ab_enable_force_pre_init_titan_logic_66400", false)) {
                d(context, 1);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073RI\u0005\u0007%s", "0", Boolean.valueOf(z));
        } else {
            d(context, 1);
        }
    }
}
