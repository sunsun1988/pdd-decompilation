package com.xunmeng.pinduoduo.apollo;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.util.n;
import com.android.efix.e;
import com.tencent.mmkv.MMKVDataWithCode;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.k;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.NoLogRunnable;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.ao;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.apollo.g.b {
    private static volatile a M;
    private static com.xunmeng.pinduoduo.apollo.e.a O;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f6747a;
    private com.xunmeng.pinduoduo.apollo.g.b P;
    private Class<? extends com.xunmeng.pinduoduo.apollo.g.b> Q = L;
    private com.xunmeng.pinduoduo.apollo.g.c R;
    private static final Class<? extends com.xunmeng.pinduoduo.apollo.g.b> L = c.class;
    public static long b = 0;
    public static long c = 0;
    public static final Map<String, Integer> d = new ConcurrentHashMap();
    public static final Map<String, Integer> e = new ConcurrentHashMap();
    private static final AtomicBoolean N = new AtomicBoolean(false);
    public static boolean f = true;
    public static boolean g = false;
    public static boolean h = false;
    public static k i = new AnonymousClass1();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apollo.a$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends i {
        public static com.android.efix.a d;

        @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
        public void a(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 20320).f1422a) {
                return;
            }
            super.a(z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071WF", "0");
            m.f(false);
        }

        @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
        public void b(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, d, false, 20324).f1422a) {
                return;
            }
            super.b(z);
            ThreadPool.getInstance().computeTask(ThreadBiz.BS, "Apollo#reportKeysUsingWhenStartup", b.f6757a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Xh", "0");
            m.j().V();
            com.xunmeng.pinduoduo.apollo.d.a.a(5000L);
            com.xunmeng.pinduoduo.apollo.d.b.a(3000L);
            com.xunmeng.pinduoduo.ah.a.a();
        }

        AnonymousClass2() {
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apollo.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private class C0378a implements com.xunmeng.pinduoduo.apollo.g.c {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6753a;

        @Override // com.xunmeng.pinduoduo.apollo.g.c
        @Deprecated
        public void c(boolean z) {
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f6753a, false, 20322).f1422a) {
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071WE\u0005\u0007%s", "0", Boolean.valueOf(z));
        }

        @Override // com.xunmeng.pinduoduo.apollo.g.c
        @Deprecated
        public boolean d(String str) {
            e c = com.android.efix.d.c(new Object[]{str}, this, f6753a, false, 20327);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Xg\u0005\u0007%s", "0", str);
            return false;
        }

        @Override // com.xunmeng.pinduoduo.apollo.g.c
        @Deprecated
        public String e(String str, String str2) {
            e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6753a, false, 20333);
            if (c.f1422a) {
                return (String) c.b;
            }
            return m.j().y(str, str2);
        }

        @Override // com.xunmeng.pinduoduo.apollo.g.c
        @Deprecated
        public String f(Map<String, String> map) {
            e c = com.android.efix.d.c(new Object[]{map}, this, f6753a, false, 20337);
            if (c.f1422a) {
                return (String) c.b;
            }
            return m.j().B(map);
        }

        @Override // com.xunmeng.pinduoduo.apollo.g.c
        @Deprecated
        public String g(String str) {
            e c = com.android.efix.d.c(new Object[]{str}, this, f6753a, false, 20338);
            if (c.f1422a) {
                return (String) c.b;
            }
            return m.j().C(str);
        }

        private C0378a() {
        }

        /* synthetic */ C0378a(a aVar, AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    private static void S() {
        if (!com.android.efix.d.c(new Object[0], null, f6747a, true, 20347).f1422a && com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            O = new com.xunmeng.pinduoduo.apollo.e.a();
            MessageCenter.getInstance().register(O, "PDD_ID_CONFIRM_4540");
        }
    }

    private com.xunmeng.pinduoduo.apollo.g.b T() {
        Class<? extends com.xunmeng.pinduoduo.apollo.g.b> cls;
        e c2 = com.android.efix.d.c(new Object[0], this, f6747a, false, 20352);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.apollo.g.b) c2.b;
        }
        if (this.P == null && (cls = this.Q) != null) {
            try {
                this.P = cls.newInstance();
            } catch (Exception e2) {
                Logger.e("PinRC.Apollo", "getProxy exception:", e2);
            }
        }
        return this.P;
    }

    public static boolean j(String str) {
        e c2 = com.android.efix.d.c(new Object[]{str}, null, f6747a, true, 20330);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        AtomicBoolean atomicBoolean = N;
        if (atomicBoolean.get()) {
            Logger.logI("PinRC.Apollo", "checkUseNewInterface shouldUseNew：" + f, "0");
            return f;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                Logger.logI("PinRC.Apollo", "checkUseNewInterface shouldUseNew：" + f, "0");
                return f;
            }
            File filesDir = PddActivityThread.getApplication().getFilesDir();
            if (filesDir == null) {
                return true;
            }
            String absolutePath = filesDir.getAbsolutePath();
            File file = new File(absolutePath, "mmkv/BS_" + str);
            File file2 = new File(absolutePath, "mmkv/" + str);
            if (!l.G(file) && l.G(file2)) {
                f = false;
                atomicBoolean.set(true);
                Logger.logI("PinRC.Apollo", "checkUseNewInterface oldFile is exist; " + str, "0");
                return false;
            }
            f = true;
            atomicBoolean.set(true);
            Logger.logI("PinRC.Apollo", "checkUseNewInterface use new file: " + str, "0");
            return true;
        }
    }

    public static void k() {
        if (com.android.efix.d.c(new Object[0], null, f6747a, true, 20339).f1422a) {
            return;
        }
        m.e(i);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            com.xunmeng.pinduoduo.arch.config.scandebugger.d.c(new com.xunmeng.pinduoduo.apollo.adapter.a());
        }
        com.xunmeng.pinduoduo.apollo.a.a.a();
        S();
        g.c(new AnonymousClass2());
    }

    public static a l() {
        e c2 = com.android.efix.d.c(new Object[0], null, f6747a, true, 20355);
        if (c2.f1422a) {
            return (a) c2.b;
        }
        if (M == null) {
            synchronized (a.class) {
                if (M == null) {
                    M = new a();
                }
            }
        }
        return M;
    }

    @Deprecated
    public static z m() {
        e c2 = com.android.efix.d.c(new Object[0], null, f6747a, true, 20357);
        if (c2.f1422a) {
            return (z) c2.b;
        }
        return m.j().ac();
    }

    @Deprecated
    public static void n(String str) {
        if (com.android.efix.d.c(new Object[]{str}, null, f6747a, true, 20358).f1422a) {
            return;
        }
        m.j().F(str);
    }

    @Deprecated
    public static void o() {
        if (com.android.efix.d.c(new Object[0], null, f6747a, true, 20366).f1422a) {
            return;
        }
        m.j().F(null);
    }

    @Deprecated
    public static void p() {
        if (com.android.efix.d.c(new Object[0], null, f6747a, true, 20372).f1422a) {
            return;
        }
        m.j().M();
    }

    @Deprecated
    public static void q() {
        if (com.android.efix.d.c(new Object[0], null, f6747a, true, 20375).f1422a) {
            return;
        }
        m.j().N();
    }

    @Deprecated
    public static void r() {
        if (com.android.efix.d.c(new Object[0], null, f6747a, true, 20377).f1422a) {
            return;
        }
        m.j().P();
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public void A(com.xunmeng.pinduoduo.arch.config.b bVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, f6747a, false, 20398).f1422a && (T = T()) != null) {
            T.A(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public void B(com.xunmeng.pinduoduo.arch.config.b bVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{bVar}, this, f6747a, false, 20401).f1422a && (T = T()) != null) {
            T.B(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public long C() {
        e c2 = com.android.efix.d.c(new Object[0], this, f6747a, false, 20402);
        if (c2.f1422a) {
            return ((Long) c2.b).longValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T != null) {
            return T.C();
        }
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public boolean D(String str, boolean z) {
        e c2 = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6747a, false, 20403);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return z;
        }
        return T.D(str, z);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public void E(com.xunmeng.pinduoduo.arch.config.d dVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{dVar}, this, f6747a, false, 20404).f1422a && (T = T()) != null) {
            T.E(dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public void F(com.xunmeng.pinduoduo.arch.config.c cVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, f6747a, false, 20405).f1422a && (T = T()) != null) {
            T.F(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public void G(com.xunmeng.pinduoduo.arch.config.c cVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, f6747a, false, 20409).f1422a && (T = T()) != null) {
            T.G(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public String H() {
        e c2 = com.android.efix.d.c(new Object[0], this, f6747a, false, 20410);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T != null) {
            return T.H();
        }
        return "0";
    }

    public com.xunmeng.pinduoduo.apollo.g.c I() {
        e c2 = com.android.efix.d.c(new Object[0], this, f6747a, false, 20415);
        if (c2.f1422a) {
            return (com.xunmeng.pinduoduo.apollo.g.c) c2.b;
        }
        if (this.R == null) {
            this.R = new C0378a(this, null);
        }
        return this.R;
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public boolean s(String str, boolean z) {
        e c2 = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6747a, false, 20380);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return z;
        }
        return T.s(str, z);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public void t(com.xunmeng.pinduoduo.apollo.g.e eVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (com.android.efix.d.c(new Object[]{eVar}, this, f6747a, false, 20381).f1422a || (T = T()) == null) {
            return;
        }
        T.t(eVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.a
    @Deprecated
    public void u(com.xunmeng.pinduoduo.apollo.g.e eVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (com.android.efix.d.c(new Object[]{eVar}, this, f6747a, false, 20383).f1422a || (T = T()) == null) {
            return;
        }
        T.u(eVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public boolean v(String str, boolean z, com.xunmeng.pinduoduo.arch.config.e eVar) {
        e c2 = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), eVar}, this, f6747a, false, 20386);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return false;
        }
        return T.v(str, z, eVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public boolean w(String str, f fVar) {
        e c2 = com.android.efix.d.c(new Object[]{str, fVar}, this, f6747a, false, 20390);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return false;
        }
        return T.w(str, fVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public boolean x(String str, f fVar) {
        e c2 = com.android.efix.d.c(new Object[]{str, fVar}, this, f6747a, false, 20393);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return false;
        }
        return T.x(str, fVar);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public String y(String str, String str2) {
        e c2 = com.android.efix.d.c(new Object[]{str, str2}, this, f6747a, false, 20396);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        com.xunmeng.pinduoduo.apollo.g.b T = T();
        if (T == null) {
            return com.pushsdk.a.d;
        }
        return T.y(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.apollo.g.d
    @Deprecated
    public void z(com.xunmeng.pinduoduo.arch.config.d dVar) {
        com.xunmeng.pinduoduo.apollo.g.b T;
        if (!com.android.efix.d.c(new Object[]{dVar}, this, f6747a, false, 20397).f1422a && (T = T()) != null) {
            T.z(dVar);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apollo.a$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements k {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f6748a;
        public final com.xunmeng.pinduoduo.arch.config.g b = new d();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.apollo.a$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public class C03751 implements com.xunmeng.pinduoduo.arch.foundation.a.e<j> {

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f6749a;
            final /* synthetic */ String b;
            final /* synthetic */ boolean c;

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.apollo.a$1$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public class C03761 implements j {

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6750a;
                final /* synthetic */ com.xunmeng.pinduoduo.mmkv.a b;
                final /* synthetic */ AtomicReference c;

                private void A(final com.xunmeng.pinduoduo.arch.config.bean.a aVar) {
                    if (com.android.efix.d.c(new Object[]{aVar}, this, f6750a, false, 20406).f1422a || !AnonymousClass1.this.b.h()) {
                        return;
                    }
                    HandlerBuilder.shareHandler(ThreadBiz.BS).post("Apollo#reportWriteError", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.apollo.a.1.1.1.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f6751a;

                        @Override // com.xunmeng.pinduoduo.threadpool.an
                        public String getSubName() {
                            e c = com.android.efix.d.c(new Object[0], this, f6751a, false, 20335);
                            if (c.f1422a) {
                                return (String) c.b;
                            }
                            return ao.a(this);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                        public boolean isNoLog() {
                            e c = com.android.efix.d.c(new Object[0], this, f6751a, false, 20323);
                            if (c.f1422a) {
                                return ((Boolean) c.b).booleanValue();
                            }
                            return com.xunmeng.pinduoduo.threadpool.z.a(this);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            long j;
                            if (com.android.efix.d.c(new Object[0], this, f6751a, false, 20318).f1422a) {
                                return;
                            }
                            boolean e = aVar.e();
                            long j2 = 0;
                            if (!com.xunmeng.pinduoduo.apollo.b.a.a().g(C03751.this.b)) {
                                Logger.logI("PinRC.Apollo", "reportWriteError moduleId: " + C03751.this.b, "0");
                                C03761 c03761 = C03761.this;
                                if (e) {
                                    j = 1;
                                } else {
                                    j = 0;
                                }
                                if (!e) {
                                    j2 = 1;
                                }
                                c03761.x(j, j2);
                                return;
                            }
                            if (e) {
                                a.J();
                            } else {
                                a.K();
                            }
                            Logger.logI("PinRC.Apollo", "reportWriteError moduleId: " + C03751.this.b + " mmkvWriteSuccessNum: " + a.b + " mmkvWriteErrorNum: " + a.c, "0");
                            if (a.b + a.c == 30) {
                                C03761.this.x(a.b, a.c);
                                a.c = 0L;
                                a.b = 0L;
                            }
                        }
                    });
                }

                private void B(final String str, final MMKVDataWithCode mMKVDataWithCode) {
                    if (com.android.efix.d.c(new Object[]{str, mMKVDataWithCode}, this, f6750a, false, 20407).f1422a || !AnonymousClass1.this.b.h()) {
                        return;
                    }
                    ThreadPool.getInstance().singleTask(ThreadBiz.BS, "Apollo#reportRead", new NoLogRunnable() { // from class: com.xunmeng.pinduoduo.apollo.a.1.1.1.2

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f6752a;

                        @Override // com.xunmeng.pinduoduo.threadpool.an
                        public String getSubName() {
                            e c = com.android.efix.d.c(new Object[0], this, f6752a, false, 20329);
                            if (c.f1422a) {
                                return (String) c.b;
                            }
                            return ao.a(this);
                        }

                        @Override // com.xunmeng.pinduoduo.threadpool.NoLogRunnable, com.xunmeng.pinduoduo.threadpool.an
                        public boolean isNoLog() {
                            e c = com.android.efix.d.c(new Object[0], this, f6752a, false, 20328);
                            if (c.f1422a) {
                                return ((Boolean) c.b).booleanValue();
                            }
                            return com.xunmeng.pinduoduo.threadpool.z.a(this);
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            int b;
                            if (com.android.efix.d.c(new Object[0], this, f6752a, false, 20321).f1422a) {
                                return;
                            }
                            Integer num = (Integer) l.h(a.d, C03751.this.b);
                            if (num == null) {
                                b = 0;
                            } else {
                                b = p.b(num);
                            }
                            Integer num2 = (Integer) l.h(a.e, C03751.this.b);
                            int b2 = num2 != null ? p.b(num2) : 0;
                            if (mMKVDataWithCode.isPutDataState()) {
                                b++;
                            } else {
                                b2++;
                            }
                            Logger.logI("PinRC.Apollo", "reportReadError moduleId: " + C03751.this.b + "  key:" + str + "   data: " + mMKVDataWithCode.isPutDataState() + " response:" + mMKVDataWithCode.getResponseData() + "  successNum:" + b + "   errorNum: " + b2, "0");
                            if (b + b2 == 50) {
                                C03761.this.y(b2, b);
                                a.e.clear();
                                a.d.clear();
                                return;
                            }
                            l.I(a.d, C03751.this.b, Integer.valueOf(b));
                            l.I(a.e, C03751.this.b, Integer.valueOf(b2));
                        }
                    });
                }

                private boolean C() {
                    e c = com.android.efix.d.c(new Object[0], this, f6750a, false, 20408);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (a.g) {
                        return a.h;
                    }
                    a.h = this.b.getBoolean("open_mmkv_interface_change_switch", true);
                    a.g = true;
                    return a.h;
                }

                private com.xunmeng.pinduoduo.arch.config.bean.a z(MMKVDataWithCode mMKVDataWithCode) {
                    e c = com.android.efix.d.c(new Object[]{mMKVDataWithCode}, this, f6750a, false, 20400);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    com.xunmeng.pinduoduo.arch.config.bean.a aVar = new com.xunmeng.pinduoduo.arch.config.bean.a();
                    aVar.b(mMKVDataWithCode.getCode());
                    aVar.d(mMKVDataWithCode.getResponseData());
                    aVar.f(mMKVDataWithCode.isPutDataState());
                    return aVar;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public boolean e(String str, String str2) {
                    e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6750a, false, 20331);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    com.xunmeng.pinduoduo.apollo.b.a a2 = com.xunmeng.pinduoduo.apollo.b.a.a();
                    if (a2.i(C03751.this.b, str, str2, this.b, this.c, a.f)) {
                        Logger.logI("PinRC.Apollo", "put string moduleId: " + C03751.this.b + " key: " + str + " value: " + str2 + " newMMKV: " + this.c, "0");
                        return true;
                    }
                    a2.h(C03751.this.b, this.c, a.f);
                    this.b.putString(str, str2);
                    if (this.c.get() != null) {
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).putString(str, str2);
                        Logger.logI("PinRC.Apollo", "put string newMMKV moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + str2, "0");
                    }
                    return true;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public String f(String str, String str2) {
                    e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6750a, false, 20340);
                    if (c.f1422a) {
                        return (String) c.b;
                    }
                    return this.b.getString(str, str2);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public boolean g(String str, boolean z) {
                    e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6750a, false, 20341);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (C()) {
                        o(str, z);
                        return true;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    this.b.putBoolean(str, z);
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "put boolean moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + z, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).putBoolean(str, z);
                    }
                    return true;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public boolean h(String str, boolean z) {
                    e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6750a, false, 20342);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (C()) {
                        com.xunmeng.pinduoduo.arch.config.bean.a p = p(str, z);
                        if (p.c() != null) {
                            return p.g((Boolean) p.c());
                        }
                        return z;
                    }
                    return this.b.getBoolean(str, z);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public boolean i(String str, long j) {
                    e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f6750a, false, 20343);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (C()) {
                        q(str, j);
                        return true;
                    } else if (com.xunmeng.pinduoduo.apollo.b.a.a().j(C03751.this.b, str, j, this.b, this.c, a.f)) {
                        Logger.logI("PinRC.Apollo", "put long moduleId: " + C03751.this.b + " key: " + str + " value: " + j + " newMMKV: " + this.c, "0");
                        return true;
                    } else {
                        com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                        this.b.putLong(str, j);
                        if (this.c.get() != null) {
                            Logger.logI("PinRC.Apollo", "put long moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + j, "0");
                            ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).putLong(str, j);
                        }
                        return true;
                    }
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public long j(String str, long j) {
                    e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f6750a, false, 20344);
                    if (c.f1422a) {
                        return ((Long) c.b).longValue();
                    }
                    if (C()) {
                        com.xunmeng.pinduoduo.arch.config.bean.a r = r(str, j);
                        if (r.c() != null) {
                            return p.c((Long) r.c());
                        }
                        return j;
                    }
                    return this.b.getLong(str, j);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public boolean k(String str, int i) {
                    e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f6750a, false, 20345);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (C()) {
                        s(str, i);
                        return true;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    this.b.putInt(str, i);
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "put int moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + i, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).putInt(str, i);
                    }
                    return true;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public int l(String str, int i) {
                    e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f6750a, false, 20346);
                    if (c.f1422a) {
                        return ((Integer) c.b).intValue();
                    }
                    if (C()) {
                        com.xunmeng.pinduoduo.arch.config.bean.a t = t(str, i);
                        if (t.c() != null) {
                            return p.b((Integer) t.c());
                        }
                        return i;
                    }
                    return this.b.getInt(str, i);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public com.xunmeng.pinduoduo.arch.config.bean.a m(String str, String str2) {
                    e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6750a, false, 20365);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    MMKVDataWithCode q = this.b.q(str, str2);
                    com.xunmeng.pinduoduo.arch.config.bean.a aVar = new com.xunmeng.pinduoduo.arch.config.bean.a();
                    aVar.b(q.getCode());
                    aVar.d(q.getResponseData());
                    aVar.f(q.isPutDataState());
                    if (this.c.get() != null) {
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).q(str, str2);
                        Logger.logI("PinRC.Apollo", "put string newMMKV moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + str2, "0");
                    }
                    return aVar;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public com.xunmeng.pinduoduo.arch.config.bean.a n(String str, String str2) {
                    e c = com.android.efix.d.c(new Object[]{str, str2}, this, f6750a, false, 20367);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    return z(this.b.s(str, str2));
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a o(String str, boolean z) {
                    e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6750a, false, 20370);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    com.xunmeng.pinduoduo.arch.config.bean.a z2 = z(this.b.p(str, z));
                    Logger.logI("PinRC.Apollo", "encode put boolean moduleId: " + C03751.this.b + "  mmkvDataWithCode: " + z2.e() + " resp: " + z2.c(), "0");
                    A(z2);
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "encode put boolean moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + z, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).p(str, z);
                    }
                    return z2;
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a p(String str, boolean z) {
                    e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6750a, false, 20373);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    MMKVDataWithCode r = this.b.r(str, z);
                    B(str, r);
                    return z(r);
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a q(String str, long j) {
                    e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f6750a, false, 20378);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    if (com.xunmeng.pinduoduo.apollo.b.a.a().j(C03751.this.b, str, j, this.b, this.c, a.f)) {
                        Logger.logI("PinRC.Apollo", "put long moduleId: " + C03751.this.b + " key: " + str + " value: " + j + " newMMKV: " + this.c, "0");
                        return new com.xunmeng.pinduoduo.arch.config.bean.a();
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    com.xunmeng.pinduoduo.arch.config.bean.a z = z(this.b.t(str, j));
                    Logger.logI("PinRC.Apollo", "encode put long moduleId: " + C03751.this.b + "  mmkvDataWithCode: " + z, "0");
                    A(z);
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "encode put long moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + j, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).t(str, j);
                    }
                    return z;
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a r(String str, long j) {
                    e c = com.android.efix.d.c(new Object[]{str, new Long(j)}, this, f6750a, false, 20382);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    MMKVDataWithCode u = this.b.u(str, j);
                    B(str, u);
                    return z(u);
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a s(String str, int i) {
                    e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f6750a, false, 20389);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    com.xunmeng.pinduoduo.arch.config.bean.a z = z(this.b.v(str, i));
                    A(z);
                    Logger.logI("PinRC.Apollo", "encode put int moduleId: " + C03751.this.b + "  mmkvDataWithCode: " + z, "0");
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "encode put int moduleId: " + C03751.this.b + "_" + this.c + " key: " + str + " value: " + i, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).v(str, i);
                    }
                    return z;
                }

                public com.xunmeng.pinduoduo.arch.config.bean.a t(String str, int i) {
                    e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f6750a, false, 20391);
                    if (c.f1422a) {
                        return (com.xunmeng.pinduoduo.arch.config.bean.a) c.b;
                    }
                    MMKVDataWithCode w = this.b.w(str, i);
                    B(str, w);
                    return z(w);
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public String u(String str) {
                    e c = com.android.efix.d.c(new Object[]{str}, this, f6750a, false, 20392);
                    if (c.f1422a) {
                        return (String) c.b;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    String b = this.b.b(str);
                    this.b.remove(str);
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "remove moduleId: " + C03751.this.b + "_" + this.c + " key: " + str, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).remove(str);
                    }
                    return b;
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public void v() {
                    if (com.android.efix.d.c(new Object[0], this, f6750a, false, 20394).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.apollo.b.a.a().h(C03751.this.b, this.c, a.f);
                    this.b.clear();
                    if (this.c.get() != null) {
                        Logger.logI("PinRC.Apollo", "clear moduleId: " + C03751.this.b + "_" + this.c, "0");
                        ((com.xunmeng.pinduoduo.mmkv.a) this.c.get()).clear();
                    }
                }

                @Override // com.xunmeng.pinduoduo.arch.config.j
                public String[] w() {
                    e c = com.android.efix.d.c(new Object[0], this, f6750a, false, 20399);
                    if (c.f1422a) {
                        return (String[]) c.b;
                    }
                    return this.b.i();
                }

                public void x(long j, long j2) {
                    if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f6750a, false, 20411).f1422a || !AnonymousClass1.this.b.h()) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "module_id", C03751.this.b);
                    l.I(hashMap, "type", "write");
                    l.I(hashMap, "report_process_name", com.xunmeng.pinduoduo.arch.config.internal.util.c.c());
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "write_error_num", Long.valueOf(j2));
                    l.I(hashMap2, "write_success_num", Long.valueOf(j));
                    Logger.logI("PinRC.Apollo", "reportWrite tagMap: " + hashMap + " longMap: " + hashMap2, "0");
                    com.xunmeng.pinduoduo.arch.config.internal.util.d.m(91576L, hashMap, null, hashMap2);
                }

                public void y(long j, long j2) {
                    if (com.android.efix.d.c(new Object[]{new Long(j), new Long(j2)}, this, f6750a, false, 20412).f1422a || !AnonymousClass1.this.b.h()) {
                        return;
                    }
                    HashMap hashMap = new HashMap();
                    l.I(hashMap, "module_id", C03751.this.b);
                    l.I(hashMap, "type", "read");
                    l.I(hashMap, "report_process_name", com.xunmeng.pinduoduo.arch.config.internal.util.c.c());
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "read_error_num", Long.valueOf(j));
                    l.I(hashMap2, "read_success_num", Long.valueOf(j2));
                    Logger.logI("PinRC.Apollo", "reportRead tagMap: " + hashMap + " longMap: " + hashMap2, "0");
                    com.xunmeng.pinduoduo.arch.config.internal.util.d.m(91576L, hashMap, null, hashMap2);
                }

                C03761(com.xunmeng.pinduoduo.mmkv.a aVar, AtomicReference atomicReference) {
                    this.b = aVar;
                    this.c = atomicReference;
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            /* renamed from: e */
            public j get() {
                com.xunmeng.pinduoduo.mmkv.a e;
                e c = com.android.efix.d.c(new Object[0], this, f6749a, false, 20319);
                if (c.f1422a) {
                    return (j) c.b;
                }
                AtomicReference<com.xunmeng.pinduoduo.mmkv.a> atomicReference = new AtomicReference<>();
                if (l.R("base-support", this.b)) {
                    String y = com.xunmeng.pinduoduo.secure_interface.d.a().y(17);
                    if (TextUtils.isEmpty(y)) {
                        com.xunmeng.pinduoduo.arch.config.i.c(ErrorCode.GetSecretKeyFail.code, "get base support key empty");
                    }
                    e = new MMKVCompat.a(MMKVModuleSource.BS, "base-support").e().d(y).a(MMKVCompat.ProcessMode.multiProcess).f();
                } else if (a.j(this.b)) {
                    e = MMKVCompat.n(MMKVModuleSource.BS, this.b, this.c, true);
                } else {
                    e = com.xunmeng.pinduoduo.ag.a.e(this.b, this.c, true, "BS");
                    com.xunmeng.pinduoduo.apollo.b.a.a().b(atomicReference, this.b, this.c);
                }
                return new C03761(e, atomicReference);
            }

            C03751(String str, boolean z) {
                this.b = str;
                this.c = z;
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public void c(long j, Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
            if (com.android.efix.d.c(new Object[]{new Long(j), map, map2, map3}, this, f6748a, false, 20326).f1422a) {
                return;
            }
            ITracker.PMMReport().customReport(new c.a().q(j).l(map).n(map2).o(map3).v());
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public k.c d() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20334);
            if (c.f1422a) {
                return (k.c) c.b;
            }
            return new k.c("00102", "001", "pinduoduo_Android");
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public k.a e() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20348);
            if (c.f1422a) {
                return (k.a) c.b;
            }
            if (com.xunmeng.pinduoduo.bridge.a.e()) {
                return new k.a(p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.ab_scan_debugger_switch")), p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.config_scan_debugger_switch")), p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.monica_scan_debugger_switch")));
            }
            return new k.a(false, false, false);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public String f(int i) {
            e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f6748a, false, 20349);
            if (c.f1422a) {
                return (String) c.b;
            }
            return com.xunmeng.pinduoduo.secure_interface.d.a().y(i);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public byte[] g(int i) {
            e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f6748a, false, 20351);
            if (c.f1422a) {
                return (byte[]) c.b;
            }
            return com.xunmeng.pinduoduo.secure_interface.d.a().z(i);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public String h() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20356);
            if (c.f1422a) {
                return (String) c.b;
            }
            return com.xunmeng.pinduoduo.basekit.a.b.b().d().a();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public void i(final k.d dVar) {
            if (com.android.efix.d.c(new Object[]{dVar}, this, f6748a, false, 20359).f1422a) {
                return;
            }
            com.xunmeng.basiccomponent.titan.i.o(10026, new com.xunmeng.basiccomponent.titan.push.b() { // from class: com.xunmeng.pinduoduo.apollo.Apollo$1$1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f6746a;

                @Override // com.xunmeng.basiccomponent.titan.push.b
                public boolean handleMessage(TitanPushMessage titanPushMessage) {
                    e c = com.android.efix.d.c(new Object[]{titanPushMessage}, this, f6746a, false, 20317);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if (titanPushMessage == null || dVar == null || titanPushMessage.bizType != 10026) {
                        return false;
                    }
                    dVar.a(titanPushMessage.msgBody);
                    return true;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public void j(Map<String, String> map) {
            if (com.android.efix.d.c(new Object[]{map}, this, f6748a, false, 20360).f1422a) {
                return;
            }
            EventTrackSafetyUtils.with(com.xunmeng.pinduoduo.arch.foundation.c.c().d()).op(EventStat.Op.EVENT).subOp("ab_trigger").append(map).track();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public boolean l() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20362);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.aimi.android.common.build.b.v();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public String m() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20363);
            if (c.f1422a) {
                return (String) c.b;
            }
            return n.k(com.xunmeng.pinduoduo.arch.foundation.c.c().d());
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public String n() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20368);
            if (c.f1422a) {
                return (String) c.b;
            }
            if (n.j()) {
                return "arm64-v8a";
            }
            return "armeabi-v7a";
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public boolean o() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20369);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.xunmeng.pinduoduo.app_status.c.a();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public String p() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20371);
            if (c.f1422a) {
                return (String) c.b;
            }
            return com.xunmeng.pinduoduo.basekit.a.b.b().c();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public Map<String, String> q() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20374);
            if (c.f1422a) {
                return (Map) c.b;
            }
            if (!AbTest.isTrue("abtest_add_soc_6850", false)) {
                return new HashMap();
            }
            Map<String, String> g = com.xunmeng.pinduoduo.minos.v2.b.g();
            if (g == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071W1", "0");
                return new HashMap();
            }
            return com.xunmeng.pinduoduo.arch.config.internal.util.b.a("soc", (String) l.h(g, "soc_name")).b("origin_soc", (String) l.h(g, "ori_soc_name")).b("gpu", (String) l.h(g, "gpu_name")).c();
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public Map<String, String> r() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20376);
            if (c.f1422a) {
                return (Map) c.b;
            }
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            HashMap<String, String> e = com.xunmeng.pinduoduo.aj.c.e(true);
            String b = com.xunmeng.pinduoduo.basekit.a.b.b().b();
            if (b != null) {
                l.I(e, "user-agent", b);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072FJ\u0005\u0007%s", "0", Long.valueOf(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis));
            return e;
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public com.xunmeng.pinduoduo.arch.foundation.a.e<j> s(String str, boolean z) {
            e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f6748a, false, 20379);
            if (c.f1422a) {
                return (com.xunmeng.pinduoduo.arch.foundation.a.e) c.b;
            }
            return com.xunmeng.pinduoduo.arch.foundation.b.a.b(new C03751(str, z));
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public boolean t(String str, com.xunmeng.pinduoduo.arch.config.internal.abexp.b bVar) {
            e c = com.android.efix.d.c(new Object[]{str, bVar}, this, f6748a, false, 20384);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.xunmeng.pinduoduo.arch.config.l.d(this, str, bVar);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public Map u() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20385);
            if (c.f1422a) {
                return (Map) c.b;
            }
            return com.xunmeng.pinduoduo.arch.config.l.f(this);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public k.b v() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20387);
            if (c.f1422a) {
                return (k.b) c.b;
            }
            return com.xunmeng.pinduoduo.arch.config.l.i(this);
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public boolean w() {
            e c = com.android.efix.d.c(new Object[0], this, f6748a, false, 20395);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            return com.xunmeng.pinduoduo.arch.config.l.j(this);
        }

        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.arch.config.k
        public com.xunmeng.pinduoduo.arch.config.g k() {
            return this.b;
        }
    }

    static /* synthetic */ long J() {
        long j = b;
        b = 1 + j;
        return j;
    }

    static /* synthetic */ long K() {
        long j = c;
        c = 1 + j;
        return j;
    }

    private a() {
    }
}
