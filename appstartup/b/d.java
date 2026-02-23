package com.xunmeng.pinduoduo.appstartup.b;

import android.os.Build;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.concurrent.TimeUnit;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private volatile com.xunmeng.pinduoduo.mmkv.a f;
    private boolean g = false;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f8100a = new d();
    }

    private com.xunmeng.pinduoduo.mmkv.a h() {
        if (this.f == null) {
            synchronized (this) {
                if (this.f == null) {
                    this.f = com.xunmeng.pinduoduo.ag.a.f("GlobalReceiver", "Startup");
                }
            }
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        long j;
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Process a2 = com.xunmeng.pinduoduo.sensitive_api.d.a.a("cmd package compile -m speed-profile -f com.xunmeng.pinduoduo", "speed-profile");
            h().putString("speed_compiled_internal_version", com.aimi.android.common.build.a.h);
            InputStream inputStream = a2.getInputStream();
            long j2 = -1;
            if (inputStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                if ("Success".equals(bufferedReader.readLine())) {
                    j = 0;
                } else {
                    j = 1;
                }
                bufferedReader.close();
                Runnable runnable = g.f8103a;
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).postDelayed("SpeedCompile#speed_profile_result_reader", runnable, 60000L);
                ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Startup).removeCallbacks(runnable);
                j2 = j;
            }
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            PLog.logI("Pdd.SpeedCompile", "compile speed-profile result = " + j2 + " and cost=" + (currentTimeMillis2 / 1000), "0");
        } catch (Exception e) {
            PLog.logE("Pdd.SpeedCompile", "compile speed-profile exception = " + e, "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        try {
            long currentTimeMillis = System.currentTimeMillis();
            com.xunmeng.pinduoduo.appstartup.b.a.a(NewBaseApplication.c());
            h().putString("speed_compiled_internal_version", com.aimi.android.common.build.a.h);
            PLog.logI("Pdd.SpeedCompile", "triggerDex2oat cost= " + ((System.currentTimeMillis() - currentTimeMillis) / 1000), "0");
        } catch (Throwable unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072my", "0");
        }
    }

    d() {
    }

    public void b() {
        String str;
        long j;
        Runnable runnable;
        boolean z = false;
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_speed_compile_switch", false);
        PLog.logI("Pdd.SpeedCompile", "triggerSpeedCompileInArt speedSwitch=" + s, "0");
        if (s && Build.VERSION.SDK_INT >= 24 && Build.VERSION.SDK_INT <= 30) {
            if (Build.VERSION.SDK_INT > 28) {
                if (AbTest.isTrue("exp_startup_trigger_dex2oat_6830", false)) {
                    z = true;
                } else {
                    return;
                }
            }
            if (l.R(com.aimi.android.common.build.a.h, h().b("speed_compiled_internal_version")) || this.g) {
                return;
            }
            if (z) {
                str = "20";
            } else {
                str = "60";
            }
            long h = com.aimi.android.common.build.b.h();
            long f = (com.xunmeng.pinduoduo.basekit.commonutil.b.f(com.xunmeng.pinduoduo.apollo.a.l().y("art_speed_compile.delay", str), 60L) * 1000) - h;
            PLog.logI("Pdd.SpeedCompile", "triggerSpeedCompileInArt delay=" + f + ",process alive=" + h, "0");
            if (f > 0) {
                j = f;
            } else {
                j = 0;
            }
            if (z) {
                runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.appstartup.b.e

                    /* renamed from: a  reason: collision with root package name */
                    private final d f8101a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8101a.e();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8101a = this;
                    }
                };
            } else {
                runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.appstartup.b.f

                    /* renamed from: a  reason: collision with root package name */
                    private final d f8102a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8102a.c();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8102a = this;
                    }
                };
            }
            ThreadPool.getInstance().scheduleTask(ThreadBiz.Startup, "SpeedCompile#triggerSpeedCompileInArt", runnable, j, TimeUnit.MILLISECONDS);
            this.g = true;
        }
    }

    public static d a() {
        return a.f8100a;
    }
}
