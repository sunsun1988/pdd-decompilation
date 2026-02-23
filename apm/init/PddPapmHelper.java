package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.apm.avoid.AvoidHelper;
import com.xunmeng.pinduoduo.apm.avoid.MiscInlineFix;
import com.xunmeng.pinduoduo.apm.avoid.QueuedWorkANRAvoidHelper;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.shook.ShadowHook;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class PddPapmHelper {
    private static Map<String, String> N;

    static void z(int i, int i2, String str) {
        y(i, i2, str, null);
    }

    /* loaded from: classes.dex */
    static class ExpBean {
        @SerializedName("enable")
        public boolean enable;
        @SerializedName("mode")
        public int mode;

        public ExpBean(boolean z, int i) {
            this.enable = z;
            this.mode = i;
        }
    }

    public static void E(ExceptionBean exceptionBean) {
        String crashThreadName;
        String exceptionName;
        String crashStacks;
        if (exceptionBean != null && Build.VERSION.SDK_INT >= 29 && (crashThreadName = exceptionBean.getCrashThreadName()) != null && crashThreadName.contains("Jit thread pool") && (exceptionName = exceptionBean.getExceptionName()) != null && exceptionName.contains("SEGV_ACCERR") && (crashStacks = exceptionBean.getCrashStacks()) != null && crashStacks.contains("libdexfile.so (_ZNK3art18CompactOffsetTable8Accessor9GetOffsetEj")) {
            SharedPreferences.Editor edit = com.xunmeng.pinduoduo.apm.common.c.h().x().edit();
            edit.putInt("last_crash_is_jit_get_offset", 1);
            edit.putLong("jit_offset_crash_time", System.currentTimeMillis()).commit();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "filterJitGetOffsetCrash save sp.");
        }
    }

    public static void F() {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        SharedPreferences x = com.xunmeng.pinduoduo.apm.common.c.h().x();
        int i = x.getInt("last_crash_is_jit_get_offset", 0);
        long j = x.getLong("jit_offset_crash_time", 0L);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "fixJitGetOffetCrash: flag = " + i + ", lastTime = " + j);
        if (i != 0 && j != 0) {
            if (System.currentTimeMillis() - j > 604800000) {
                com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putInt("last_crash_is_jit_get_offset", 0).putLong("jit_offset_crash_time", 0L).commit();
            }
            z(100299, 1000, "hit jit crash");
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("apm_exp_disable_jit_offset_655", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y) && com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
                z(100299, 1001, "fix jit getOffset crash");
                MiscInlineFix.j();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "begin disableJitCompileTask");
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "fixJitGetOffetCrash: exp not hit, return!");
        }
    }

    public static boolean H() {
        return h("ab_papm_enable_report_cold_start_cmt_7090", true);
    }

    public static void J(final String str, final boolean z) {
        Runnable runnable = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String K = PddPapmHelper.K();
                    File file = new File(K, str);
                    boolean exists = file.exists();
                    boolean h = PddPapmHelper.h(str, z);
                    if (exists == h) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "tag not change: " + str + " value: " + exists);
                    } else if (h) {
                        File file2 = new File(K);
                        if (!file2.exists()) {
                            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.apm.init.PddPapmHelper$5#run");
                        }
                        file.createNewFile();
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "make tag " + str);
                    } else {
                        file.delete();
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "delete tag " + str);
                    }
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Helper", "file tag change error!", e);
                }
            }
        };
        runnable.run();
        L(str, runnable);
    }

    public static String K() {
        return com.xunmeng.pinduoduo.apm.common.c.h().F() + File.separator + "tag";
    }

    public static boolean M() {
        return h("papm_enable_network_utils_8050", false);
    }

    public static void b() {
        File file = new File(com.xunmeng.pinduoduo.apm.common.c.h().F(), "backup_info");
        if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return;
        }
        HashMap hashMap = new HashMap();
        String h = com.xunmeng.pinduoduo.apm.common.protocol.a.a().h();
        if (TextUtils.isEmpty(h)) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pddId", h);
        String f = com.xunmeng.pinduoduo.apm.common.utils.g.f(hashMap);
        if (TextUtils.isEmpty(f)) {
            return;
        }
        com.xunmeng.pinduoduo.apm.common.utils.d.b(f, file);
    }

    public static String c(String str) {
        Map<String, String> map = N;
        if (map != null) {
            return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        File file = new File(com.xunmeng.pinduoduo.apm.common.c.h().F(), "backup_info");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return com.pushsdk.a.d;
        }
        String d = com.xunmeng.pinduoduo.apm.common.utils.d.d(com.xunmeng.pinduoduo.aop_defensor.l.H(file));
        if (TextUtils.isEmpty(d)) {
            return com.pushsdk.a.d;
        }
        Map<String, String> map2 = (Map) com.xunmeng.pinduoduo.apm.common.utils.g.i(d, TypeToken.get(Map.class));
        N = map2;
        if (map2 == null) {
            return com.pushsdk.a.d;
        }
        return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map2, str);
    }

    public static void f() {
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 23) {
            long[] d = AvoidHelper.d();
            if (d == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "saveSymbols arr == null");
                return;
            }
            int length = d.length;
            for (int i = 0; i < length; i++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.c(d, i) == 0) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "saveSymbols arr[i] == 0");
                    return;
                }
            }
            SharedPreferences.Editor edit = com.xunmeng.pinduoduo.apm.common.c.h().x().edit();
            for (int i2 = 0; i2 < d.length; i2++) {
                edit.putLong("symbol_" + i2, com.xunmeng.pinduoduo.aop_defensor.l.c(d, i2));
            }
            edit.putLong("symbol_time", System.currentTimeMillis());
            edit.commit();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "saveSymbols finish.");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "saveSymbols is not 5.x or 6.x manufacture, return.");
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT < 19) {
            return false;
        }
        try {
            Field declaredField = Class.forName("android.webkit.WebViewFactory").getDeclaredField("sProviderInstance");
            declaredField.setAccessible(true);
            if (declaredField.get(null) == null) {
                return false;
            }
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Vss", "checkSysWebViewLoaded", e);
            return false;
        }
    }

    public static String i(String str, String str2) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return str2;
        }
        try {
            str2 = AbTest.getStringValue(str, str2);
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "get AbTest exp value: key " + str + " value " + str2);
            return str2;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Helper", "get AbTest exp value error:", th);
            return str2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void n() {
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 28) {
            int f = AvoidHelper.f();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "hookEglCreateWindowSurface res is: " + f);
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidHWEBACrash < 5.0 or > 9.0, return.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void p() {
        if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 23) {
            int g = AvoidHelper.g();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "hookPthreadExit res is: " + g);
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidThreadExitCallbackCrash not 5.x or 6.x device, return.");
    }

    public static void s() {
        if (Build.VERSION.SDK_INT == 25 && com.xunmeng.pinduoduo.apm.common.utils.c.q()) {
            if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookJitCompileMethod_4VIVOY75 not main process, return.");
                return;
            } else if (!j("ab_enable_fix_JIT_crash_4_VIVOY75_631", true)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookJitCompileMethod_4VIVOY75 ab not hit, return.");
                return;
            } else {
                AvoidHelper.c();
                return;
            }
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookJitCompileMethod_4VIVOY75 not vivo y75 | 7.1.x device return.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void w() {
        if (!j("ab_enable_fix_jni_thread_leak_6320", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2FixJniThreadLeak ab not hit, return.");
            return;
        }
        int g = AvoidHelper.g();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "hookPthreadExit res is: " + g);
    }

    static void y(int i, int i2, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i2).q(i).p(str).B(map).F());
    }

    public static void A() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixGcRelatedAnr not main process, return.");
        } else if (Build.VERSION.SDK_INT < 26) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixGcRelatedAnr os < android O, return.");
        } else {
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("apm_exp_footprint_640", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "expVal empty, return!");
                return;
            }
            final ExpBean expBean = (ExpBean) com.xunmeng.pinduoduo.apm.common.utils.g.d(y, ExpBean.class);
            if (expBean == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "expBean == null, return.");
            } else if (!expBean.enable) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixGcRelatedAnr exp not hit, return.");
            } else if (v() != 0) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixGcRelatedAnr, shadowhook init failed, return.");
                z(100278, 1000, "shadowhook init failed");
            } else if (!MiscInlineFix.f()) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "SetIdleFootprint Init failure! return!");
                z(100278, 1001, "SetIdleFootprint Init failure");
            } else {
                PapmThreadPool.b().h().postDelayed("#PddPapmHelper#fixGcRelatedAnr", new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Class<?> cls = Class.forName("dalvik.system.VMRuntime");
                            cls.getMethod("registerNativeAllocation", Integer.TYPE).invoke(cls.getMethod("getRuntime", new Class[0]).invoke(null, new Object[0]), 0);
                            long maxMemory = Runtime.getRuntime().maxMemory();
                            long j = Runtime.getRuntime().totalMemory();
                            long j2 = maxMemory / 6;
                            if (maxMemory >= 134217728 && maxMemory <= 536870912) {
                                if (j > 0 && j <= j2) {
                                    if (expBean.mode == 1) {
                                        j2 = Math.min(j2, 2 * j);
                                    }
                                    long max = Math.max(j2, 20971520L);
                                    MiscInlineFix.g(max);
                                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "SetIdealFootprint success! maxMem = " + maxMemory + ", totalMem = " + j + ", idealFootprint = " + max);
                                    return;
                                }
                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "will return! totalMem is " + j);
                                int i = r1;
                                PddPapmHelper.z(i, 1004, "totalMem is " + j);
                                return;
                            }
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "abnormal, will return! maxMem is " + maxMemory + ", totalMem is " + j);
                            int i2 = r1;
                            PddPapmHelper.z(i2, 1003, "maxMem is " + maxMemory + ", totalMem is " + j);
                        } catch (Throwable th) {
                            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Fix", "fixGcRelatedAnr", th);
                            PddPapmHelper.z(r1, 1002, com.xunmeng.pinduoduo.aop_defensor.l.r(th));
                        }
                    }
                }, 5000L);
            }
        }
    }

    public static void B() {
        if (!com.aimi.android.common.build.b.i() && !com.aimi.android.common.build.b.k()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "optCheckGcForNative not main or titan process, return.");
        } else if (Build.VERSION.SDK_INT < 29) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "optCheckGcForNative os < android Q, return.");
        } else if (v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "optCheckGcForNative, shadowhook init failed, return.");
        } else {
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("apm_gc_for_native_663", com.pushsdk.a.d);
            if (TextUtils.isEmpty(y)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "optCheckGcForNative exp not open, return!");
                return;
            }
            b bVar = (b) com.xunmeng.pinduoduo.apm.common.utils.g.d(y, b.class);
            if (bVar == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "optCheckGcForNative GcConfig is null, return!");
            } else {
                MiscInlineFix.h(bVar.f6622a, bVar.b, bVar.c);
            }
        }
    }

    public static void C() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "logSwapBuffer not main process, return.");
        } else if (v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "logSwapBuffer, shadowhook init failed, return.");
        } else if (!RomOsUtil.m()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "logSwapBuffer, not oppo manufacture, return.");
        } else if (Build.VERSION.SDK_INT != 29) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "logSwapBuffer not android10, return.");
        } else if (!h("apm_log_swap_buffer_6640", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "logSwapBuffer ab not hit.");
        } else {
            MiscInlineFix.e();
        }
    }

    public static void D() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixApplyProxy not main process, return.");
        } else if (v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixApplyProxy, shadowhook init failed, return.");
        } else if (Build.VERSION.SDK_INT != 29 && Build.VERSION.SDK_INT != 28) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixApplyProxy not android9 and android10, return.");
        } else {
            String y = com.xunmeng.pinduoduo.arch.config.m.j().y("apm_fix_destroy_6660", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y) && com.xunmeng.pinduoduo.aop_defensor.l.R("true", y)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixApplyProxy expVal = " + y);
                MiscInlineFix.i();
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixApplyProxy exp not hit.");
        }
    }

    public static void G() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "not main process! return!");
            return;
        }
        String i = i("ab_apm_monitor_barrier_v2", null);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "BarrierMonitorConfig:" + i);
        a aVar = (a) com.xunmeng.pinduoduo.apm.common.utils.g.d(i, a.class);
        if (aVar == null || !aVar.f6621a) {
            return;
        }
        MiscInlineFix.k(aVar.c, aVar.b, new MiscInlineFix.a() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.4
            @Override // com.xunmeng.pinduoduo.apm.avoid.MiscInlineFix.a
            public void a(String str) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Helper", "Find Barrier!");
                String o = com.xunmeng.pinduoduo.api_router.a.a.a().o();
                String m = com.xunmeng.pinduoduo.api_router.a.a.a().m();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lastPageUrl", o);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lastPageInfo", m);
                PddPapmHelper.y(100303, 1001, "Find Barrier", hashMap);
            }
        });
    }

    public static boolean I(String str) {
        try {
            return new File(K(), str).exists();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Helper", "file tag get error!", e);
            return false;
        }
    }

    public static void L(String str, final Runnable runnable) {
        if (!TextUtils.isEmpty(str) && runnable != null) {
            AbTest.registerKeyChangeListener(str, false, new com.xunmeng.core.ab.api.d() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.6
                @Override // com.xunmeng.core.ab.api.b
                public void c() {
                    try {
                        runnable.run();
                    } catch (Exception e) {
                        com.xunmeng.pinduoduo.apm.common.b.h("Papm.Helper", "ab key change callback error!", e);
                    }
                }
            });
        }
    }

    private static boolean O() {
        boolean z;
        if (com.xunmeng.pinduoduo.apm.crash.core.a.R() - com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("jit_crash_time", 0L) < 604800000) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "lastCrashIsJitCrash res: " + z);
        return z;
    }

    private static long[] P() {
        SharedPreferences x = com.xunmeng.pinduoduo.apm.common.c.h().x();
        if (x.getLong("symbol_time", 0L) < System.currentTimeMillis() - SystemClock.elapsedRealtime()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "getSymbols symbol change, return.");
            return null;
        }
        long[] jArr = new long[4];
        boolean z = false;
        int i = 0;
        while (true) {
            if (i < 4) {
                jArr[i] = x.getLong("symbol_" + i, 0L);
                if (com.xunmeng.pinduoduo.aop_defensor.l.c(jArr, i) == 0) {
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        if (!z) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "getSymbols symbolUsable: " + z);
            return null;
        }
        return jArr;
    }

    public static boolean a() {
        if (RomOsUtil.n() && (Build.VERSION.SDK_INT == 26 || Build.VERSION.SDK_INT == 27)) {
            return true;
        }
        return false;
    }

    public static void d() {
        if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot not 64 process, return.");
        } else if (Build.VERSION.SDK_INT >= 24 && Build.VERSION.SDK_INT <= 30) {
            if (RomOsUtil.m() && Build.VERSION.SDK_INT == 25) {
                int b2 = AvoidHelper.b();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot oppo|7.1 device, hook res:" + b2);
            } else if (com.xunmeng.pinduoduo.apm.common.utils.c.n() && Build.VERSION.SDK_INT <= 25 && !com.xunmeng.pinduoduo.apm.common.utils.c.q()) {
                int b3 = AvoidHelper.b();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot mtk|7.x device, hook res:" + b3);
            } else if (com.xunmeng.pinduoduo.apm.common.utils.c.p() && com.xunmeng.pinduoduo.apm.common.utils.c.o() && Build.VERSION.SDK_INT == 24) {
                int b4 = AvoidHelper.b();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot huawei|qcom|7.0 device, hook res:" + b4);
            } else if (O()) {
                int b5 = AvoidHelper.b();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot last crash is jit crash, hook res:" + b5);
            }
        } else {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot api level not hit, return.");
        }
    }

    public static void e() {
        if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkDisableJitFlagOrNot not 64 process, return.");
        } else if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 23) {
            if (RomOsUtil.m() && Build.VERSION.SDK_INT == 23) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout is oppo 6.x manufacture, return.");
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long[] P = P();
            if (P == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout symbol change, return.");
                return;
            }
            int a2 = AvoidHelper.a(P);
            long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout hook time cost: " + elapsedRealtime2 + " res: " + a2);
        } else {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout is not 5.x or 6.x manufacture, return.");
        }
    }

    public static boolean h(String str, boolean z) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return z;
        }
        try {
            return AbTest.isTrue(str, z);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Helper", "getAbTestValue error:", th);
            return z;
        }
    }

    @Deprecated
    public static boolean j(String str, boolean z) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return z;
        }
        try {
            return com.xunmeng.pinduoduo.apollo.a.l().s(str, z);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Helper", "getAbValue error:", th);
            return z;
        }
    }

    public static String k(String str, String str2) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return str2;
        }
        try {
            return com.xunmeng.pinduoduo.arch.config.m.j().y(str, str2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Helper", "getExpValue error:", th);
            return str2;
        }
    }

    public static String l(String str, String str2) {
        if (com.xunmeng.pinduoduo.apm.common.c.h().K()) {
            return str2;
        }
        try {
            return Configuration.getInstance().getConfiguration(str, str2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.j("Papm.Helper", "getConfiguration error:", th);
            return str2;
        }
    }

    public static com.xunmeng.pinduoduo.apm.e.e m() {
        String b2;
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        if (o != null && o.j()) {
            b2 = com.xunmeng.pinduoduo.e.i.b("ab_start_looper_monitor_autotest_6970", com.pushsdk.a.d);
        } else {
            b2 = com.xunmeng.pinduoduo.e.i.b("ab_start_looper_monitor_6630", com.pushsdk.a.d);
        }
        return (com.xunmeng.pinduoduo.apm.e.e) com.xunmeng.pinduoduo.apm.common.utils.g.d(b2, com.xunmeng.pinduoduo.apm.e.e.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void q() {
        if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidHWVRICrash not main process, return.");
        } else if (Build.VERSION.SDK_INT != 27 && Build.VERSION.SDK_INT != 28) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidHWVRICrash not 8.1 or 9.0, return.");
        } else if (!RomOsUtil.q() && !RomOsUtil.p()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2AvoidHWVRICrash not honor|huawei device, return.");
        } else {
            com.xunmeng.pinduoduo.apm.avoid.a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void r() {
        if (com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout4ArmV7 not 32 process, return.");
        } else if (Build.VERSION.SDK_INT >= 21 && Build.VERSION.SDK_INT <= 23) {
            if (RomOsUtil.m() && Build.VERSION.SDK_INT == 23) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout is oppo 6.x manufacture, return.");
            } else if (!j("ab_enable_fix_ULFFTSAT_crash_4ARMv7_630", false)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout4ArmV7 ab not hit, return.");
            } else if (v() != 0) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout4ArmV7 shadowHook init fail");
            } else {
                long[] P = P();
                if (P == null) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout4ArmV7 symbols is null, return.");
                } else {
                    AvoidHelper.a(P);
                }
            }
        } else {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "checkHookGCSuspendAllTimeout4ArmV7 is not 5.x or 6.x manufacture, return.");
        }
    }

    public static void t() {
        if (!com.aimi.android.common.build.b.i()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixThreadExitCallback not main process, return.");
        } else if (Build.VERSION.SDK_INT != 23 && Build.VERSION.SDK_INT != 21 && Build.VERSION.SDK_INT != 22) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixThreadExitCallback os not android M, return.");
        } else if (!RomOsUtil.m() && !RomOsUtil.n()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixThreadExitCallback manufacture neither oppo nor vivo, return.");
        } else if (!j("ab_enable_fix_ThreadExitCallback_630", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixThreadExitCallback ab not hit, return.");
        } else {
            if (v() != 0) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "shadowhook init failed, return.");
            }
            MiscInlineFix.b();
        }
    }

    public static void u() {
        if (!com.aimi.android.common.build.b.i() && !com.aimi.android.common.build.b.k()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "not main or titan process, return!");
        } else if (Build.VERSION.SDK_INT >= 26) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixArtThreadDumpState os Version >= O, return.");
        } else if (!j("ab_enable_fix_fixArtThreadDumpState_649", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixArtThreadDumpState ab not hit, return.");
        } else if (v() != 0) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Fix", "fixArtThreadDumpState shadowhook init failed, return.");
        } else {
            MiscInlineFix.d();
        }
    }

    public static int v() {
        final Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        if (!com.aimi.android.common.util.k.r(n, "shadowhook")) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.PddPapmHelper", "shadowhook file not ready, return.");
            PapmThreadPool.b().f(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(r1);
                    com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.1.1
                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onFailed(String str, String str2) {
                            Object[] objArr = new Object[2];
                            objArr[0] = str;
                            if (str2 == null) {
                                str2 = com.pushsdk.a.d;
                            }
                            objArr[1] = str2;
                            com.xunmeng.pinduoduo.apm.common.b.k("Papm.PddPapmHelper", "%s so fetch fail, msg:%s", objArr);
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onReady(String str) {
                            com.xunmeng.pinduoduo.apm.common.b.f("Papm.PddPapmHelper", "%s so fetch success", str);
                        }

                        @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                        public void onLocalSoCheckEnd(boolean z, List list) {
                            v.a(this, z, list);
                        }
                    });
                }
            }, 5000L);
            return -1;
        }
        return ShadowHook.e(new ShadowHook.b().a(new ShadowHook.c() { // from class: com.xunmeng.pinduoduo.apm.init.PddPapmHelper.2
            @Override // com.xunmeng.pinduoduo.shook.ShadowHook.c
            public void c(String str) {
                com.aimi.android.common.util.k.n(n, str);
            }
        }).b(ShadowHook.Mode.UNIQUE).c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void x() {
        if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2HookLogHeapCorruption not 64 bit, return.");
        } else if (!j("ab_enable_hook_LHC_6320", false)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "check2HookLogHeapCorruption ab not hit, return.");
        } else {
            int i = AvoidHelper.i();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Avoid", "hookLogHeapCorruption res: " + i);
        }
    }

    /* loaded from: classes.dex */
    static class a {
        @SerializedName("enable_check")

        /* renamed from: a  reason: collision with root package name */
        boolean f6621a;
        @SerializedName("enable_fix")
        boolean b;
        @SerializedName("block_threshold_millis")
        int c;

        a() {
        }
    }

    /* loaded from: classes.dex */
    static class b {
        @SerializedName("mode")

        /* renamed from: a  reason: collision with root package name */
        int f6622a;
        @SerializedName("delaySeconds")
        int b;
        @SerializedName("intervalSeconds")
        int c;

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void o() {
        QueuedWorkANRAvoidHelper.a();
    }
}
