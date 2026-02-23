package com.xunmeng.pinduoduo.almighty.init;

import android.app.Application;
import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import cc.suitalk.ipcinvoker.type.IPCVoid;
import com.xunmeng.almighty.ai.session.AlmightySeriesSessionJni;
import com.xunmeng.almighty.ai.session.AlmightySingleSessionJni;
import com.xunmeng.almighty.client.bean.ContainerSharedConfig;
import com.xunmeng.almighty.client.e.b;
import com.xunmeng.almighty.client.thread.AlmightyQueueExecutor;
import com.xunmeng.almighty.config.AlmightyConfigSystem;
import com.xunmeng.almighty.file.AlmightyFileSystem;
import com.xunmeng.almighty.ocr.AlmightyOcrDetector;
import com.xunmeng.almighty.pnnplugins.ocr.OcrSessionJni;
import com.xunmeng.almighty.report.AlmightyReporter;
import com.xunmeng.almighty.service.ai.bean.QueueExecuteStrategy;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.almighty.d.m;
import com.xunmeng.pinduoduo.almighty.d.n;
import com.xunmeng.pinduoduo.almighty.d.o;
import com.xunmeng.pinduoduo.almighty.d.p;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.dynamic_so.y;
import com.xunmeng.pinduoduo.faceantispoofing.almighty.FaceAntiSpoofingSessionJni;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import com.xunmeng.pinduoduo.threadpool.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlmightyPuppetImpl implements com.xunmeng.almighty.sdk.c, MessageReceiver {
    public static com.android.efix.a c;
    private static volatile boolean o;
    private static volatile boolean p;
    public boolean e;
    private String q;
    private boolean s;
    private String t;
    private String u;
    private ScheduledFuture<?> v;
    private long w;
    public com.xunmeng.almighty.client.thread.a d = new AlmightyQueueExecutor(new QueueExecuteStrategy(), 2, AlmightyQueueExecutor.ThreadType.IO);
    private volatile AtomicBoolean r = new AtomicBoolean(false);
    private final com.aimi.android.common.b.a x = new com.aimi.android.common.b.a() { // from class: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.1
        @Override // com.aimi.android.common.b.a
        public void a(final Map<String, String> map) {
            if (com.aimi.android.common.build.a.r && com.xunmeng.almighty.client.a.z()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071RI", "0");
                return;
            }
            AlmightyPuppetImpl.this.d.a(new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.1.1
                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return z.a(this);
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!com.xunmeng.almighty.client.a.j()) {
                        Logger.logV(com.pushsdk.a.d, "\u0005\u00071RH", "0");
                    } else {
                        com.xunmeng.almighty.client.a.i(map);
                    }
                }
            }, "Almighty#Event");
        }

        @Override // com.aimi.android.common.b.a
        public void b(Map map, Map map2) {
            com.aimi.android.common.b.b.a(this, map, map2);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class a implements cc.suitalk.ipcinvoker.b<IPCVoid, IPCVoid> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(IPCVoid iPCVoid, cc.suitalk.ipcinvoker.c<IPCVoid> cVar) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071S7", "0");
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static final class b implements cc.suitalk.ipcinvoker.b<IPCVoid, Boolean> {
        @Override // cc.suitalk.ipcinvoker.b
        /* renamed from: b */
        public void a(IPCVoid iPCVoid, cc.suitalk.ipcinvoker.c<Boolean> cVar) {
            if (cVar != null) {
                cVar.i(Boolean.valueOf(com.xunmeng.pinduoduo.basekit.f.a.a().c()));
            }
        }

        private b() {
        }
    }

    private void A(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 3117).f1422a) {
            return;
        }
        com.xunmeng.almighty.client.a.h();
        if (z) {
            if (!com.xunmeng.pinduoduo.almighty.a.a.c()) {
                I();
            }
            MessageCenter.getInstance().unregister(this, BotMessageConstants.APP_GO_TO_FRONT);
            MessageCenter.getInstance().unregister(this, BotMessageConstants.APP_GO_TO_BACK);
            MessageCenter.getInstance().unregister(this, "almighty_run_almighty_test");
            MessageCenter.getInstance().unregister(this, "almighty_show_almighty_console");
        }
    }

    private String B(Context context, AlmightyConfigSystem almightyConfigSystem) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, almightyConfigSystem}, this, c, false, 3119);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (this.t == null) {
            if (C(almightyConfigSystem)) {
                this.t = l.F(context) + com.xunmeng.pinduoduo.almighty.b.a.f6301a;
            } else {
                this.t = l.F(context);
            }
        }
        return this.t;
    }

    private boolean C(AlmightyConfigSystem almightyConfigSystem) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{almightyConfigSystem}, this, c, false, 3120);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        String string = almightyConfigSystem.getString("almighty_android", com.pushsdk.a.d);
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        try {
            return k.a(string).optBoolean("multiprocess", true);
        } catch (JSONException e) {
            Logger.e("Almighty.AlmightyPuppetImpl", "runMultiProc: ", e);
            return true;
        }
    }

    private void E(final boolean z, AlmightyConfigSystem almightyConfigSystem) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), almightyConfigSystem}, this, c, false, 3123).f1422a || !z) {
            return;
        }
        almightyConfigSystem.f("ab_almighty_open_4840", new com.xunmeng.almighty.config.a.a(this, z) { // from class: com.xunmeng.pinduoduo.almighty.init.c
            private final AlmightyPuppetImpl b;
            private final boolean c;

            @Override // com.xunmeng.almighty.config.a.a
            public void a(String str, boolean z2) {
                this.b.l(this.c, str, z2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
            }
        });
    }

    private void F(AlmightyReporter almightyReporter, AlmightyStartEntry almightyStartEntry, boolean z, long j) {
        if (com.android.efix.d.c(new Object[]{almightyReporter, almightyStartEntry, new Byte(z ? (byte) 1 : (byte) 0), new Long(j)}, this, c, false, 3124).f1422a) {
            return;
        }
        int b2 = l.b(AnonymousClass4.f6339a, almightyStartEntry.ordinal());
        if (b2 == 1 || b2 == 2 || b2 == 3) {
            com.xunmeng.almighty.client.k.a.g(almightyReporter, "framework_process", com.xunmeng.almighty.client.a.f(), J(almightyStartEntry), (int) Math.ceil(((float) (SystemClock.elapsedRealtime() - j)) / 1000.0f), z);
        }
    }

    private void G(final Context context, AlmightyConfigSystem almightyConfigSystem, final AlmightyReporter almightyReporter, final String str, final long j) {
        if (com.android.efix.d.c(new Object[]{context, almightyConfigSystem, almightyReporter, str, new Long(j)}, this, c, false, 3125).f1422a) {
            return;
        }
        ThreadPool.getInstance().scheduleTask(ThreadBiz.Almighty, "Almighty#ReportStartRate", new Runnable(this, almightyReporter, context, str, j) { // from class: com.xunmeng.pinduoduo.almighty.init.d

            /* renamed from: a  reason: collision with root package name */
            private final AlmightyPuppetImpl f6341a;
            private final AlmightyReporter b;
            private final Context c;
            private final String d;
            private final long e;

            @Override // java.lang.Runnable
            public void run() {
                this.f6341a.k(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6341a = this;
                this.b = almightyReporter;
                this.c = context;
                this.d = str;
                this.e = j;
            }
        }, 3000L, TimeUnit.MILLISECONDS);
        try {
            K(context, almightyReporter, str, j);
        } catch (Exception e) {
            Logger.w("Almighty.AlmightyPuppetImpl", "reportFrameworkProcessStartRate", e);
        }
    }

    private synchronized void H() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 3126).f1422a) {
            return;
        }
        if (!this.r.get()) {
            com.aimi.android.common.stat.e.a(this.x);
            this.r.set(true);
        }
    }

    private synchronized void I() {
        if (com.android.efix.d.c(new Object[0], this, c, false, 3127).f1422a) {
            return;
        }
        this.r.set(false);
        com.aimi.android.common.stat.e.b(this.x);
    }

    private int J(AlmightyStartEntry almightyStartEntry) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{almightyStartEntry}, this, c, false, 3129);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int value = almightyStartEntry.getValue();
        if (almightyStartEntry == AlmightyStartEntry.TIMER_START) {
            return (int) (value + this.w);
        }
        return value;
    }

    private boolean L(Context context, String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{context, str}, this, c, false, 3131);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        try {
            return cc.suitalk.ipcinvoker.e.j(context, str);
        } catch (Exception e) {
            Logger.w("Almighty.AlmightyPuppetImpl", "isFrameworkProcessStart", e);
            return false;
        }
    }

    private void y(final Application application, final AlmightyConfigSystem almightyConfigSystem, final AlmightyReporter almightyReporter, final String str) {
        if (com.android.efix.d.c(new Object[]{application, almightyConfigSystem, almightyReporter, str}, this, c, false, 3115).f1422a) {
            return;
        }
        final String B = B(application, almightyConfigSystem);
        com.xunmeng.almighty.client.e.b.d(new b.InterfaceC0128b(almightyConfigSystem) { // from class: com.xunmeng.pinduoduo.almighty.init.a
            private final AlmightyConfigSystem b;

            @Override // com.xunmeng.almighty.client.e.b.InterfaceC0128b
            public void a(Exception exc) {
                AlmightyPuppetImpl.n(this.b, exc);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = almightyConfigSystem;
            }
        });
        com.xunmeng.almighty.client.e.b.e(new b.a() { // from class: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.2
            @Override // com.xunmeng.almighty.client.e.b.a
            public List<com.xunmeng.almighty.client.e.a> b(int i) {
                if (i <= 0) {
                    return Collections.emptyList();
                }
                List<ExceptionBean> N = com.xunmeng.pinduoduo.apm.crash.core.a.l().N(i);
                if (N != null && !N.isEmpty()) {
                    ArrayList arrayList = new ArrayList(l.u(N));
                    Iterator V = l.V(N);
                    while (V.hasNext()) {
                        ExceptionBean exceptionBean = (ExceptionBean) V.next();
                        if (exceptionBean != null) {
                            arrayList.add(new com.xunmeng.almighty.client.e.a(exceptionBean.getExceptionName(), exceptionBean.getExceptionInfo(), exceptionBean.getCrashStacks(), exceptionBean.getCrashTime()));
                        }
                    }
                    return arrayList;
                }
                return Collections.emptyList();
            }

            @Override // com.xunmeng.almighty.client.e.b.a
            public com.xunmeng.almighty.client.e.a a() {
                ExceptionBean M = com.xunmeng.pinduoduo.apm.crash.core.a.l().M();
                if (M != null) {
                    return new com.xunmeng.almighty.client.e.a(M.getExceptionName(), M.getExceptionInfo(), M.getCrashStacks(), M.getCrashTime());
                }
                return null;
            }
        });
        com.xunmeng.almighty.client.a.d(application, new com.xunmeng.almighty.client.g.b() { // from class: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.3
            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.b.a.a.b c() {
                return new com.xunmeng.almighty.b.a.a.a();
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.b.a.b.a d() {
                return new com.xunmeng.almighty.b.a.b.a() { // from class: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.3.1
                    @Override // com.xunmeng.almighty.b.a.b.a
                    public void b(String str2) throws RuntimeException {
                        try {
                            com.aimi.android.common.util.k.n(application, str2);
                        } catch (Throwable th) {
                            throw new RuntimeException(th);
                        }
                    }

                    @Override // com.xunmeng.almighty.b.a.b.a
                    public boolean a(String str2) {
                        try {
                            b(str2);
                            return true;
                        } catch (RuntimeException e) {
                            Logger.w("Almighty.AlmightyPuppetImpl", "SoLoader.load", e);
                            return false;
                        }
                    }

                    @Override // com.xunmeng.almighty.b.a.b.a
                    public boolean c(Context context, String str2) {
                        return com.aimi.android.common.util.k.r(context, str2);
                    }

                    @Override // com.xunmeng.almighty.b.a.b.a
                    public String d(String str2) {
                        return y.c(str2);
                    }
                };
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public List<com.xunmeng.almighty.j.a> e() {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "single", AlmightySingleSessionJni.class);
                l.I(hashMap, "series", AlmightySeriesSessionJni.class);
                l.I(hashMap, "face_anti_spoofing", FaceAntiSpoofingSessionJni.class);
                l.I(hashMap, "bank_card", OcrSessionJni.class);
                l.I(hashMap, "identity_card", OcrSessionJni.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new com.xunmeng.almighty.pai.a(hashMap));
                arrayList.addAll(com.xunmeng.pinduoduo.almighty.a.a.b());
                return arrayList;
            }

            @Override // com.xunmeng.almighty.client.g.a
            public AlmightyFileSystem h() {
                return new com.xunmeng.pinduoduo.almighty.d.k(application, almightyConfigSystem);
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.report.a j() {
                return new n(almightyReporter);
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.a.a k() {
                return new com.xunmeng.pinduoduo.almighty.d.b(application);
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public boolean o() {
                boolean i = AlmightyPuppetImpl.this.i(str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071SM\u0005\u0007%b", "0", Boolean.valueOf(i));
                return i;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public boolean p() {
                return AlmightyPuppetImpl.this.e;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.k.a q() {
                return new p();
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.container.b f() {
                return com.xunmeng.pinduoduo.almighty.a.a.a();
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.client.console.c.a l() {
                if (!com.xunmeng.pinduoduo.bridge.a.e()) {
                    return null;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071S8", "0");
                com.xunmeng.almighty.client.console.c.a aVar = new com.xunmeng.almighty.client.console.c.a();
                aVar.i(true);
                aVar.b(com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.x("almighty.toast_tr")));
                aVar.d(com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.x("almighty.test_toast")));
                aVar.f(com.xunmeng.pinduoduo.aop_defensor.p.g(com.xunmeng.pinduoduo.bridge.a.x("almighty.main_run")));
                return aVar;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public boolean a() {
                return true;
            }

            @Override // com.xunmeng.almighty.client.g.a
            public String b() {
                return B;
            }

            @Override // com.xunmeng.almighty.client.g.a
            public AlmightyConfigSystem g() {
                return almightyConfigSystem;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public AlmightyReporter i() {
                return almightyReporter;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public com.xunmeng.almighty.client.console.b m() {
                return f.b;
            }

            @Override // com.xunmeng.almighty.client.g.b, com.xunmeng.almighty.client.g.a
            public long n() {
                return com.aimi.android.common.build.b.f884a;
            }
        });
        com.xunmeng.almighty.service.ai.a.W(com.xunmeng.pinduoduo.almighty.c.c.class);
        AlmightyOcrDetector.b(com.xunmeng.pinduoduo.almighty.c.d.class);
        com.xunmeng.almighty.d.a.b(com.xunmeng.pinduoduo.almighty.c.a.class);
    }

    @Override // com.xunmeng.almighty.sdk.c
    public synchronized boolean a() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 3111);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        } else if (o) {
            return true;
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            com.xunmeng.almighty.file.a.a(new m());
            Application c3 = NewBaseApplication.c();
            if (c3 == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071Sc", "0");
                return false;
            }
            String b2 = com.xunmeng.almighty.l.b.b(c3);
            this.u = b2;
            if (TextUtils.isEmpty(b2)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00071St", "0");
                return false;
            }
            cc.suitalk.ipcinvoker.f.b();
            com.xunmeng.pinduoduo.almighty.d.e eVar = new com.xunmeng.pinduoduo.almighty.d.e(c3);
            o a2 = o.a();
            this.q = com.xunmeng.almighty.l.b.c(c3);
            this.s = TextUtils.equals(l.F(c3), this.q);
            y(c3, eVar, a2, this.u);
            o = true;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071SR\u0005\u0007%d", "0", Long.valueOf(SystemClock.elapsedRealtime() - elapsedRealtime));
            return true;
        }
    }

    @Override // com.xunmeng.almighty.sdk.c
    public boolean b() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 3112);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return z(this.s);
    }

    public boolean g() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 3113);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return h();
    }

    public synchronized boolean h() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, c, false, 3114);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        } else if (!a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tf", "0");
            return false;
        } else {
            return z(this.s);
        }
    }

    public boolean i(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, c, false, 3122);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Boolean bool = (Boolean) com.xunmeng.almighty.client.h.b.c(str, null, b.class, 2500);
        if (bool == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(boolean z, String str, boolean z2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071UB\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z2));
        if (z2) {
            z(z);
        } else {
            A(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r7, "almighty_run_almighty_test") != false) goto L15;
     */
    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(com.xunmeng.pinduoduo.basekit.message.Message0 r7) {
        /*
            r6 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 0
            r1[r2] = r7
            com.android.efix.a r3 = com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.c
            r4 = 3128(0xc38, float:4.383E-42)
            com.android.efix.e r1 = com.android.efix.d.c(r1, r6, r3, r2, r4)
            boolean r1 = r1.f1422a
            if (r1 == 0) goto L13
            return
        L13:
            if (r7 != 0) goto L16
            return
        L16:
            java.lang.String r7 = r7.name
            boolean r1 = android.text.TextUtils.isEmpty(r7)
            if (r1 == 0) goto L1f
            return
        L1f:
            r1 = -1
            int r3 = com.xunmeng.pinduoduo.aop_defensor.l.i(r7)
            r4 = 3
            r5 = 2
            switch(r3) {
                case -2008640565: goto L47;
                case -844089281: goto L3d;
                case -605464802: goto L34;
                case 414297781: goto L2a;
                default: goto L29;
            }
        L29:
            goto L51
        L2a:
            java.lang.String r2 = "almighty_show_almighty_console"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r2)
            if (r7 == 0) goto L51
            r2 = 1
            goto L52
        L34:
            java.lang.String r3 = "almighty_run_almighty_test"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r3)
            if (r7 == 0) goto L51
            goto L52
        L3d:
            java.lang.String r2 = "app_go_to_front_4750"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r2)
            if (r7 == 0) goto L51
            r2 = 3
            goto L52
        L47:
            java.lang.String r2 = "app_go_to_back_4750"
            boolean r7 = com.xunmeng.pinduoduo.aop_defensor.l.R(r7, r2)
            if (r7 == 0) goto L51
            r2 = 2
            goto L52
        L51:
            r2 = -1
        L52:
            if (r2 == 0) goto L67
            if (r2 == r0) goto L63
            if (r2 == r5) goto L5f
            if (r2 == r4) goto L5b
            goto L6a
        L5b:
            com.xunmeng.almighty.client.a.n()
            goto L6a
        L5f:
            com.xunmeng.almighty.client.a.m()
            goto L6a
        L63:
            com.xunmeng.almighty.client.a.p()
            goto L6a
        L67:
            com.xunmeng.almighty.client.a.o()
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl.onReceive(com.xunmeng.pinduoduo.basekit.message.Message0):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.almighty.init.AlmightyPuppetImpl$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6339a;

        static {
            int[] iArr = new int[AlmightyStartEntry.values().length];
            f6339a = iArr;
            try {
                iArr[AlmightyStartEntry.PROCESS_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6339a[AlmightyStartEntry.TIMER_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6339a[AlmightyStartEntry.START_3S.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum AlmightyStartEntry {
        PROCESS_START(1),
        CONFIG_AB_CHANGE(2),
        CONFIG_UPDATE(3),
        CONFIG_COMPONENT_LIST_UPDATE(4),
        COMPONENT_UPDATE(5),
        LOGIN(6),
        CONFIG_TIMEOUT(7),
        START_OPTIONAL(8),
        START_LIVELOAD(9),
        START_3S(10),
        TIMER_START(100);
        
        private int value;

        AlmightyStartEntry(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    private static synchronized void D(com.xunmeng.almighty.sdk.a aVar) {
        synchronized (AlmightyPuppetImpl.class) {
            if (com.android.efix.d.c(new Object[]{aVar}, null, c, true, 3121).f1422a) {
                return;
            }
            if (!p) {
                p = true;
                if (aVar.l().isHitTest("ab_almighty_minos_6300", false)) {
                    com.xunmeng.pinduoduo.minos.v2.b.b();
                }
            }
        }
    }

    private void K(final Context context, final AlmightyReporter almightyReporter, final String str, final long j) {
        if (com.android.efix.d.c(new Object[]{context, almightyReporter, str, new Long(j)}, this, c, false, 3130).f1422a) {
            return;
        }
        ContainerSharedConfig j2 = com.xunmeng.almighty.client.c.a.b().j();
        long starterTryCount = j2.getStarterTryCount();
        this.w = starterTryCount;
        if (starterTryCount <= 0) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00071TX\u0005\u0007%d", "0", Long.valueOf(starterTryCount));
            return;
        }
        long starterInterval = j2.getStarterInterval();
        long starterDelay = j2.getStarterDelay();
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071Uo\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(starterInterval), Long.valueOf(starterDelay));
        ScheduledFuture<?> scheduledFuture = this.v;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.v = ThreadPool.getInstance().scheduleWithFixedDelay(ThreadBiz.Almighty, "Almighty#StartReport", new Runnable(this, almightyReporter, context, str, j) { // from class: com.xunmeng.pinduoduo.almighty.init.e

            /* renamed from: a  reason: collision with root package name */
            private final AlmightyPuppetImpl f6342a;
            private final AlmightyReporter b;
            private final Context c;
            private final String d;
            private final long e;

            @Override // java.lang.Runnable
            public void run() {
                this.f6342a.j(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6342a = this;
                this.b = almightyReporter;
                this.c = context;
                this.d = str;
                this.e = j;
            }
        }, starterDelay, starterInterval, TimeUnit.MILLISECONDS);
    }

    public static AlmightyPuppetImpl f() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, c, true, 3110);
        if (c2.f1422a) {
            return (AlmightyPuppetImpl) c2.b;
        }
        com.xunmeng.almighty.sdk.c b2 = com.xunmeng.almighty.sdk.b.b();
        if (b2 instanceof AlmightyPuppetImpl) {
            return (AlmightyPuppetImpl) b2;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00071RM", "0");
        synchronized (AlmightyPuppetImpl.class) {
            com.xunmeng.almighty.sdk.c b3 = com.xunmeng.almighty.sdk.b.b();
            if (b3 instanceof AlmightyPuppetImpl) {
                return (AlmightyPuppetImpl) b3;
            }
            com.xunmeng.almighty.sdk.b.a(AlmightyPuppetImpl.class);
            com.xunmeng.almighty.sdk.c b4 = com.xunmeng.almighty.sdk.b.b();
            if (b4 instanceof AlmightyPuppetImpl) {
                return (AlmightyPuppetImpl) b4;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071S3", "0");
            return new AlmightyPuppetImpl();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(AlmightyConfigSystem almightyConfigSystem, Exception exc) {
        if (!almightyConfigSystem.isHitTest("ab_almighty_report_exception_5160", false)) {
            return;
        }
        if ((exc instanceof RemoteException) && !almightyConfigSystem.isHitTest("ab_almighty_report_remote_exception_5180", false)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.crash.core.a.l().v(exc);
    }

    private synchronized boolean z(boolean z) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, c, false, 3116);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        final com.xunmeng.almighty.sdk.a b2 = com.xunmeng.almighty.client.a.b();
        if (b2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Tg", "0");
            return false;
        } else if (com.xunmeng.almighty.client.a.k()) {
            return true;
        } else {
            final AlmightyConfigSystem l = b2.l();
            boolean isHitTest = l.isHitTest("ab_almighty_open_4840", true);
            E(z, l);
            if (!isHitTest) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071Th", "0");
                return false;
            }
            final String C = com.xunmeng.almighty.client.a.C();
            boolean equals = TextUtils.equals(C, this.q);
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            if (z) {
                if (!com.xunmeng.pinduoduo.almighty.a.a.c()) {
                    if (!this.e) {
                        cc.suitalk.ipcinvoker.f.c(C, null, a.class, null);
                    }
                    if (!l.R(C, this.u)) {
                        ThreadPool.getInstance().delayTask(ThreadBiz.Almighty, "Almighty#ReportStartRate", new Runnable(this, b2, l, C, elapsedRealtime) { // from class: com.xunmeng.pinduoduo.almighty.init.b

                            /* renamed from: a  reason: collision with root package name */
                            private final AlmightyPuppetImpl f6340a;
                            private final com.xunmeng.almighty.sdk.a b;
                            private final AlmightyConfigSystem c;
                            private final String d;
                            private final long e;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f6340a.m(this.b, this.c, this.d, this.e);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f6340a = this;
                                this.b = b2;
                                this.c = l;
                                this.d = C;
                                this.e = elapsedRealtime;
                            }
                        }, 1000L);
                    }
                }
                D(b2);
            } else if (equals) {
                if (l.isHitTest("ab_almighty_check_force_kill_5230", true)) {
                    List<ExceptionBean> N = com.xunmeng.pinduoduo.apm.crash.core.a.l().N(3);
                    if (N != null && l.u(N) >= 3) {
                        ExceptionBean exceptionBean = (ExceptionBean) l.y(N, 0);
                        ExceptionBean exceptionBean2 = (ExceptionBean) l.y(N, 1);
                        ExceptionBean exceptionBean3 = (ExceptionBean) l.y(N, 2);
                        String crashStacks = exceptionBean.getCrashStacks();
                        String crashStacks2 = exceptionBean2.getCrashStacks();
                        String crashStacks3 = exceptionBean3.getCrashStacks();
                        long crashTime = exceptionBean.getCrashTime() - exceptionBean2.getCrashTime();
                        long crashTime2 = exceptionBean2.getCrashTime() - exceptionBean3.getCrashTime();
                        long currentTimeMillis = System.currentTimeMillis() - exceptionBean.getCrashTime();
                        if (Math.abs(crashTime) < 60000 && Math.abs(crashTime2) < 60000 && Math.abs(currentTimeMillis) < 259200000 && crashStacks != null && crashStacks.contains("almighty") && crashStacks2 != null && crashStacks2.contains("almighty") && crashStacks3 != null && crashStacks3.contains("almighty")) {
                            this.e = true;
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00071Tq", "0");
                            com.xunmeng.pinduoduo.almighty.f.a.b();
                            return false;
                        }
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tr", "0");
                }
            }
            boolean g = com.xunmeng.almighty.client.a.g();
            if (z) {
                if (!com.xunmeng.pinduoduo.almighty.a.a.c()) {
                    H();
                }
                if (com.aimi.android.common.g.c.f().g()) {
                    com.xunmeng.almighty.client.a.m();
                } else {
                    com.xunmeng.almighty.client.a.n();
                }
                if (g) {
                    MessageCenter.getInstance().register(this, BotMessageConstants.APP_GO_TO_FRONT);
                    MessageCenter.getInstance().register(this, BotMessageConstants.APP_GO_TO_BACK);
                    MessageCenter.getInstance().register(this, "almighty_run_almighty_test");
                    MessageCenter.getInstance().register(this, "almighty_show_almighty_console");
                }
            } else if (equals && !com.xunmeng.pinduoduo.almighty.a.a.c() && g) {
                com.xunmeng.pinduoduo.almighty.a.a.d();
            }
            if (!g) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071TJ", "0");
            }
            return g;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(AlmightyReporter almightyReporter, Context context, String str, long j) {
        if (this.v == null) {
            return;
        }
        F(almightyReporter, AlmightyStartEntry.TIMER_START, L(context, str), j);
        long j2 = this.w - 1;
        this.w = j2;
        if (j2 <= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071UA", "0");
            ScheduledFuture<?> scheduledFuture = this.v;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.v = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(AlmightyReporter almightyReporter, Context context, String str, long j) {
        F(almightyReporter, AlmightyStartEntry.START_3S, L(context, str), j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(com.xunmeng.almighty.sdk.a aVar, AlmightyConfigSystem almightyConfigSystem, String str, long j) {
        G(aVar.i(), almightyConfigSystem, aVar.p(), str, j);
    }
}
