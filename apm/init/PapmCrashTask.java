package com.xunmeng.pinduoduo.apm.init;

import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.memorydump.JavaHeapDumper;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.apm.avoid.AvoidHelper;
import com.xunmeng.pinduoduo.apm.avoid.MiscInlineFix;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.fastjs.main.FastJS;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PapmCrashTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    private static void h(final Context context) {
        if (!PddPapmHelper.j("ab_enable_monitor_battery_633", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Battery", "ab not hit! return!");
            return;
        }
        PapmThreadPool.b().h().postDelayed("Papm#Battery", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.6
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT < 21) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Battery", "below android L. get battery level return!");
                    return;
                }
                try {
                    int intProperty = ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Battery", "current battery level: " + intProperty);
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.apm.common.b.j("Papm.Battery", "get battery level, exception occur: ", th);
                }
                PapmThreadPool.b().h().postDelayed("Papm#Battery", this, Consts.UPLOAD_TIME_OUT);
            }
        }, Consts.UPLOAD_TIME_OUT);
    }

    private void b() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitPatrons not main process, return.");
        } else {
            com.xunmeng.pinduoduo.apm.vss.a.a().b();
        }
    }

    private void c() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitThreadStackTrimmer not main process, return.");
        } else if (!PddPapmHelper.j("ab_enable_thread_stack_trim_5910", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitThreadStackTrimmer not enable, return.");
        } else {
            String[] strArr = null;
            String l = PddPapmHelper.l("Papm.thread_stack_trim_blacklist", com.pushsdk.a.d);
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitThreadStackTrimmer config is: " + l);
            if (!TextUtils.isEmpty(l)) {
                try {
                    JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(l);
                    if (c.length() > 0) {
                        strArr = new String[c.length()];
                        int length = c.length();
                        for (int i = 0; i < length; i++) {
                            strArr[i] = c.getString(i);
                        }
                    }
                } catch (JSONException e) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Vss", "check2InitThreadStackTrimmer format json error.", e);
                }
            }
            com.xunmeng.pinduoduo.apm.vss.a.a().d(strArr, false);
        }
    }

    private void d() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidDamageFrameCrash not main process, return.");
        } else if (Build.VERSION.SDK_INT < 31) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidDamageFrameCrash os version < 12, return.");
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.S("REDMI", Build.BRAND)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidDamageFrameCrash not REDMI device, return.");
        } else {
            int h = AvoidHelper.h();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "hookEglSetDamageRegionKHR res: " + h);
        }
    }

    private void e() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidAssertNoErrorCrash not main process, return.");
        } else if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidAssertNoErrorCrash not 64 process, return.");
        } else if (Build.VERSION.SDK_INT != 27) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidAssertNoErrorCrash os not 8.1.0, return.");
        } else if (!RomOsUtil.n()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidAssertNoErrorCrash not vivo device, return.");
        } else if (!PddPapmHelper.j("ab_enable_fix_ANE_crash_6230", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidAssertNoErrorCrash ab not hit, return.");
        } else {
            AvoidHelper.e();
        }
    }

    private void f() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixAddLiveBytesAndScanRefCrash not main process, return.");
        } else if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixAddLiveBytesAndScanRefCrash not 64 process, return.");
        } else if (Build.VERSION.SDK_INT != 29 && Build.VERSION.SDK_INT != 30) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixAddLiveBytesAndScanRefCrash os not android Q or R, return.");
        } else if (!PddPapmHelper.j("ab_enable_AddLiveBytesAndScanRef_630", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixAddLiveBytesAndScanRefCrash ab not hit, return.");
        } else if (PddPapmHelper.v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "init shadowhook failed, return.");
        } else {
            MiscInlineFix.a();
        }
    }

    private void g() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixDecStrong not main process, return.");
        } else if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixDecStrong not 64 process, return.");
        } else if (Build.VERSION.SDK_INT != 29 && Build.VERSION.SDK_INT != 28) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixDecStrong os not android Q or P, return.");
        } else if (!PddPapmHelper.j("ab_enable_fix_DecStrong_630", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixThreadExitCallback ab not hit, return.");
        } else if (PddPapmHelper.v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "init shadowhook failed, return.");
        } else {
            MiscInlineFix.c();
        }
    }

    public void a() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer not main process, return.");
        } else if (!PddPapmHelper.j("ab_enable_WVPreAllocTrimmer_5920", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer not enable, return.");
        } else {
            FastJS.WebViewKernelType webViewKernelType = FastJS.getWebViewKernelType();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer kernelType: " + webViewKernelType);
            if (webViewKernelType != FastJS.WebViewKernelType.NONE && webViewKernelType != FastJS.WebViewKernelType.SYSTEM) {
                boolean g = PddPapmHelper.g();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer checkSysWebViewLoaded: " + g);
                if (g) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer sys web view loaded, return.");
                    return;
                } else {
                    com.xunmeng.pinduoduo.apm.vss.a.a().c();
                    return;
                }
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "check2InitWVPreAllocTrimmer not x5 or meco kernel, return.");
        }
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        com.xunmeng.pinduoduo.apm.common.c.h().p();
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return;
        }
        if (com.aimi.android.common.build.b.k() && PddPapmHelper.a()) {
            return;
        }
        if (Build.VERSION.SDK_INT > 21) {
            com.xunmeng.pinduoduo.apm.leak.b.b().c(new h());
            try {
                com.xunmeng.pinduoduo.apm.leak.a.a e = com.xunmeng.pinduoduo.web_util.c.e(context);
                if (e != null) {
                    com.xunmeng.pinduoduo.apm.leak.b.b().f(e);
                }
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.PapmCrashTask", "registerLeakCallback exception", th);
            }
        }
        com.xunmeng.pinduoduo.apm.nleak.b.a().b(new i());
        d();
        e();
        b();
        c();
        PddPapmHelper.f();
        JavaHeapDumper.c();
        f();
        g();
        h(context);
        PapmThreadPool.b().h().postDelayed("PapmCrashTask#check2InitWVPreAllocTrimmer", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.1
            @Override // java.lang.Runnable
            public void run() {
                PapmCrashTask.this.a();
            }
        }, 20000L);
        PapmThreadPool.b().h().postDelayed("PapmCrashTask#NLeakMonitor", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.2
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.nleak.b.a().g(com.xunmeng.pinduoduo.apm.nleak.a.a());
                com.xunmeng.pinduoduo.apm.nleak.b.a().h(context);
                com.xunmeng.pinduoduo.apm.nleak.b.a().c(com.xunmeng.pinduoduo.apm.nleak.a.a());
                if (!com.aimi.android.common.build.a.U) {
                    com.xunmeng.pinduoduo.apm.nleak.b.a().e(com.xunmeng.pinduoduo.apm.nleak.a.a());
                }
            }
        }, 3000L);
        PapmThreadPool.b().h().post("PapmCrashTask#initRiskPlugin", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.3
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.risk.a.d().e(new o());
            }
        });
        PapmThreadPool.b().h().post("PapmCrashTask#bitmapPlugin", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.4
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.bitmap.b.a().b(new d());
                com.xunmeng.pinduoduo.apm.bitmap.b.a().d();
            }
        });
        PapmThreadPool.b().h().postDelayed("PapmCrashTask#BinderMonitorPlugin", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PapmCrashTask.5
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.apm.a.a.a().b(new c());
            }
        }, 3000L);
        com.xunmeng.pinduoduo.apm.crash.core.g.a();
    }
}
