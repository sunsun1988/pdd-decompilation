package com.xunmeng.pinduoduo.arch.config.e;

import android.app.PddActivityThread;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8154a;
    private static final AtomicBoolean q = new AtomicBoolean(false);
    private static int r = CommandConfig.VIDEO_DUMP;
    private static final AtomicBoolean s = new AtomicBoolean(false);
    private static final AtomicBoolean t = new AtomicBoolean(false);
    private static final AtomicBoolean u = new AtomicBoolean(false);
    private static int v = 1;
    private static int w = 1;
    private static int x = 1;
    private static Boolean y;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8156a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8156a, false, 4225).f1422a) {
                return;
            }
            g.j();
            g.h();
            g.m();
            g.c();
        }
    }

    private static boolean A(float f, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Float(f), str}, null, f8154a, true, 4245);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        int i = l.i(com.xunmeng.pinduoduo.arch.config.internal.i.d(str + com.xunmeng.pinduoduo.arch.foundation.c.c().e().a()).toUpperCase()) % 100;
        if (i < 0) {
            i += 100;
        }
        Logger.logI("PinRC.GrayUtils", "isInGray bucket: " + i + " gray: " + f, "0");
        if (i >= f * 100.0f) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4226);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (y == null) {
            y = Boolean.valueOf(l.G(new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT).getAbsolutePath(), "fromJson.config")));
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072q2\u0005\u0007%s", "0", y);
        return p.g(y);
    }

    public static void c() {
        if (com.android.efix.d.c(new Object[0], null, f8154a, true, 4235).f1422a) {
            return;
        }
        y = Boolean.valueOf(AbTest.isTrue("ab_enable_opt_ab_exp_track_new_config_from_json_6990", false));
        Logger.logI("PinRC.GrayUtils", "setOptAbExpTrackNewConfigFromJson = " + y, "0");
        z(p.g(y));
        m.aj("ab_enable_opt_ab_exp_track_new_config_from_json_6990", false, h.f8157a);
    }

    public static int d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4229);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        AtomicBoolean atomicBoolean = q;
        if (atomicBoolean.get()) {
            return r;
        }
        synchronized (atomicBoolean) {
            r = com.xunmeng.pinduoduo.arch.config.internal.d.b().l("report_frequency", CommandConfig.VIDEO_DUMP);
            atomicBoolean.set(true);
        }
        return r;
    }

    public static int e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4230);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        AtomicBoolean atomicBoolean = s;
        if (atomicBoolean.get()) {
            return v;
        }
        synchronized (atomicBoolean) {
            v = com.xunmeng.pinduoduo.arch.config.internal.d.b().l("report_config_frequency", 1);
            atomicBoolean.set(true);
        }
        return v;
    }

    public static int f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4232);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        AtomicBoolean atomicBoolean = t;
        if (atomicBoolean.get()) {
            return w;
        }
        synchronized (atomicBoolean) {
            w = com.xunmeng.pinduoduo.arch.config.internal.d.b().l("report_ab_frequency", 1);
            atomicBoolean.set(true);
        }
        return w;
    }

    public static int g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4233);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        AtomicBoolean atomicBoolean = u;
        if (atomicBoolean.get()) {
            return x;
        }
        synchronized (atomicBoolean) {
            x = com.xunmeng.pinduoduo.arch.config.internal.d.b().l("report_exp_frequency", 1);
            atomicBoolean.set(true);
        }
        return x;
    }

    public static void h() {
        if (com.android.efix.d.c(new Object[0], null, f8154a, true, 4238).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.config.internal.d.b().g("open_del_useless_file", m.j().z("open_del_useless_file", false));
        m.aj("open_del_useless_file", false, new com.xunmeng.pinduoduo.arch.config.f() { // from class: com.xunmeng.pinduoduo.arch.config.e.g.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8155a;

            @Override // com.xunmeng.pinduoduo.arch.config.f
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, f8155a, false, 4222).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.arch.config.internal.d.b().g("open_del_useless_file", m.j().z("open_del_useless_file", false));
            }
        });
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4236);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.aimi.android.common.build.a.f883a) {
            return true;
        }
        return com.xunmeng.pinduoduo.arch.config.internal.d.b().h("open_del_useless_file", false);
    }

    public static void j() {
        if (com.android.efix.d.c(new Object[0], null, f8154a, true, 4242).f1422a) {
            return;
        }
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.arch.config.internal.util.f.a().c());
        if (a2 == 0) {
            a2 = CommandConfig.VIDEO_DUMP;
        }
        com.xunmeng.pinduoduo.arch.config.internal.d.b().k("report_frequency", a2);
        com.xunmeng.pinduoduo.arch.config.internal.d.b().k("report_config_frequency", com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.arch.config.internal.util.f.a().e()));
        com.xunmeng.pinduoduo.arch.config.internal.d.b().k("report_ab_frequency", com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.arch.config.internal.util.f.a().d()));
        com.xunmeng.pinduoduo.arch.config.internal.d.b().k("report_exp_frequency", com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.arch.config.internal.util.f.a().f()));
    }

    public static void k() {
        if (com.android.efix.d.c(new Object[0], null, f8154a, true, 4239).f1422a) {
            return;
        }
        ThreadPool.getInstance().scheduleTask(ThreadBiz.BS, "RemoteConfig#setDelayGray", new a(), VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT, TimeUnit.MILLISECONDS);
    }

    public static int l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4241);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return com.xunmeng.pinduoduo.arch.config.internal.d.b().l("config.days_interval_for_update_exp_immediate", 30);
    }

    public static void m() {
        if (com.android.efix.d.c(new Object[0], null, f8154a, true, 20994).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.config.internal.d.b().k("config.days_interval_for_update_exp_immediate", com.xunmeng.pinduoduo.arch.config.e.a.L(m.j().t("config.days_interval_for_update_exp_immediate", "30")));
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 4243);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return A(com.xunmeng.pinduoduo.basekit.commonutil.b.g(com.xunmeng.pinduoduo.arch.config.internal.util.f.a().g(), 0.0f), "open_report_local_data_empty");
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8154a, true, 21001);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return A(com.xunmeng.pinduoduo.basekit.commonutil.b.g(m.j().t("config.open_abtest_use_system_call_7010", "0"), 0.0f), com.pushsdk.a.d);
    }

    private static void z(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f8154a, true, 4228).f1422a) {
            return;
        }
        File file = new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT).getAbsolutePath(), "fromJson.config");
        if (z) {
            if (!l.G(file)) {
                try {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072qw\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(StorageApi.a(file, "com.xunmeng.pinduoduo.arch.config.util.f_0")), file.getAbsolutePath());
                } catch (Exception e) {
                    Logger.e("PinRC.GrayUtils", "realSetOptAbExpTrackNewConfigFromJson createNewFile exception ", e);
                }
            }
        } else if (l.G(file)) {
            try {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072qy\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "com.xunmeng.pinduoduo.arch.config.util.GrayUtils")), file.getAbsolutePath());
            } catch (Exception e2) {
                Logger.e("PinRC.GrayUtils", "realSetOptAbExpTrackNewConfigFromJson delete exception ", e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p() {
        Boolean valueOf = Boolean.valueOf(AbTest.isTrue("ab_enable_opt_ab_exp_track_new_config_from_json_6990", false));
        y = valueOf;
        z(p.g(valueOf));
    }
}
