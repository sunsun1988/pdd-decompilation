package com.xunmeng.pinduoduo.shake.c;

import android.app.Activity;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static void a(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "register");
        l.I(hashMap, "biz_name", str);
        h(hashMap, null, null);
    }

    public static void b(String str, String str2, int i) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "success");
        l.I(hashMap, "biz_name", str);
        l.I(hashMap, "algorithm", str2);
        l.I(hashMap, "sensitivity", String.valueOf(i));
        h(hashMap, null, null);
    }

    public static void c(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "rcvd_failed");
        l.I(hashMap, "biz_name", str);
        h(hashMap, null, null);
    }

    public static void d(String str, int i) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "failed_retry_application");
        l.I(hashMap, "biz_name", str);
        l.I(hashMap, "sensor_delay", String.valueOf(i));
        h(hashMap, null, null);
    }

    public static void e(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "register_error");
        l.I(hashMap, "biz_name", str);
        h(hashMap, null, null);
    }

    public static void f(String str, String str2, int i, int i2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "algorithm_exception");
        l.I(hashMap, "biz_name", str);
        l.I(hashMap, "algorithm", str2);
        l.I(hashMap, "sensitivity", String.valueOf(i));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "exception_times", Float.valueOf(i2));
        h(hashMap, null, hashMap2);
    }

    public static void g(String str, long j, int i) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", "sensor_rcvd");
        l.I(hashMap, "biz_name", str);
        l.I(hashMap, "sensor_delay", String.valueOf(i));
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "rcvd_time", Float.valueOf((float) j));
        h(hashMap, null, hashMap2);
    }

    private static void h(Map<String, String> map, Map<String, String> map2, Map<String, Float> map3) {
        l.I(map, "phone_model", DeviceUtil.getPhoneModel());
        l.I(map, "gray_key", a.b());
        l.I(map, "foreground", String.valueOf(com.xunmeng.pinduoduo.aa.a.a().d()));
        l.I(map, "multi_window", i());
        Logger.logI("ShakeDetector.ShakeMonitor", String.valueOf(map), "0");
        ITracker.PMMReport().customReport(new c.a().q(10989L).l(map).n(map2).p(map3).v());
    }

    private static String i() {
        Object invoke;
        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
        if (Build.VERSION.SDK_INT < 24 || b == null || !b.isInMultiWindowMode()) {
            return "NON_MULTI_WINDOW";
        }
        try {
            if (!RomOsUtil.b() || e.a().c("ro.miui.ui.version.code", com.pushsdk.a.d).compareTo("11") < 0 || (invoke = Class.forName("android.app.Activity").getMethod("getWindowingMode", new Class[0]).invoke(b, new Object[0])) == null) {
                return "MUlTI_WINDOW";
            }
            if (((Integer) invoke).intValue() != 5) {
                return "MUlTI_WINDOW";
            }
            return "XIAOMI_FLOAT";
        } catch (Exception e) {
            Logger.e("ShakeDetector.ShakeMonitor", "error in MiUI getWindowingMode : ", e);
            return "MUlTI_WINDOW";
        }
    }
}
