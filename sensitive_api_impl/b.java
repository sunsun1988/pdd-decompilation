package com.xunmeng.pinduoduo.sensitive_api_impl;

import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.util.p;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.app.ProcessNameUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static void c(String str, String str2) {
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074O6\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", "record on app background", str, str2);
    }

    public static void f(String str) {
        m(str, "0");
    }

    public static void g(String str) {
        if (TextUtils.equals("com.xunmeng.pinduoduo.force_permission.ImeiDialogApiController", str)) {
            return;
        }
        m(str, "1");
    }

    private static boolean i(String str, String str2, String str3) {
        if ("com.xunmeng.basiccomponent.marmot.TrackDeviceInfo".equals(str3) || "com.xunmeng.pinduoduo.common.track.ErrorEventTrack".equals(str3)) {
            return true;
        }
        if (TextUtils.equals("getConnectionInfo", str2) && !c.e()) {
            return true;
        }
        if (TextUtils.equals("sensor", str) && !c.f()) {
            return true;
        }
        if (TextUtils.equals("access_clipboard", str) && !c.g()) {
            return true;
        }
        if (TextUtils.equals("com.xunmeng.pinduoduo.common.screenshot.ScreenshotManagerV2", str3) && !c.m()) {
            return true;
        }
        if (TextUtils.equals("access_clipboard_api", str) && !c.h()) {
            return true;
        }
        if (TextUtils.equals("read_external_storage", str) && !c.i()) {
            return true;
        }
        if (TextUtils.equals("read_phone_state", str) && !c.j()) {
            return true;
        }
        if (TextUtils.equals("access_wake_lock", str) && !c.n()) {
            return true;
        }
        return false;
    }

    @Deprecated
    public static void a(String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI("SAPDD", "call method[%s] caller[%s]", "0", str + str2, str3 + "  trace:\n" + Log.getStackTraceString(new Throwable()));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ns\u0005\u0007%s\u0005\u0007%s", "0", str + str2, str3);
    }

    public static void b(String str, String str2, String str3) {
        String a2 = com.xunmeng.pinduoduo.sa.d.a.a(str);
        String b = com.xunmeng.pinduoduo.sa.d.a.b(str2);
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", b, a2, str3 + "  trace:\n" + Log.getStackTraceString(new Throwable()));
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Nz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", b, a2, str3);
        }
        if (com.aimi.android.common.build.a.T) {
            com.xunmeng.pinduoduo.sensitive_api_impl.h.c.a(a2, b, str3, new Throwable());
        }
        if (p.f1125a || !j() || i(a2, b, str3) || NewBaseApplication.getContext() == null) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.f.b.d().h(a2, b, str3, com.xunmeng.pinduoduo.app_status.c.a());
    }

    public static void d(String str, String str2, Map<String, String> map, String str3) {
        if (!c.c()) {
            return;
        }
        b(str, str2, str3);
    }

    public static void e(int i, String str, String str2, String str3) {
        if (!c.C()) {
            return;
        }
        String a2 = com.xunmeng.pinduoduo.sa.d.a.a(str);
        String b = com.xunmeng.pinduoduo.sa.d.a.b(str2);
        if (NewBaseApplication.getContext() == null) {
            return;
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.f.b.d().g(i, a2, b, str3, com.xunmeng.pinduoduo.app_status.c.a());
    }

    public static void h(String str) {
        if (!c.E()) {
            return;
        }
        boolean n = com.xunmeng.pinduoduo.permission.b.c.n(NewBaseApplication.getContext(), "android.permission.ACCESS_FINE_LOCATION");
        boolean a2 = com.xunmeng.pinduoduo.sa.b.a.a();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ow\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(n), Boolean.valueOf(a2));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "mac");
        linkedHashMap.put("caller", str);
        linkedHashMap.put("hasLocationPermission", String.valueOf(n));
        linkedHashMap.put("privacyPassed", String.valueOf(a2));
        linkedHashMap.put("process", ProcessNameUtil.currentProcessName());
        ITracker.PMMReport().customReport(new c.a().q(91108L).l(linkedHashMap).v());
    }

    private static boolean j() {
        if (!AbTest.instance().isFlowControl("ab_sa_monitor_sensitive_api_call_5860", false) && !l() && !k()) {
            return false;
        }
        return true;
    }

    private static boolean k() {
        if (!com.aimi.android.common.build.b.i() && c.l() && !com.xunmeng.pinduoduo.app_status.c.a()) {
            return true;
        }
        return false;
    }

    private static boolean l() {
        if (com.aimi.android.common.build.b.i() && c.k() && !com.xunmeng.pinduoduo.app_status.c.a()) {
            return true;
        }
        return false;
    }

    private static void m(String str, String str2) {
        if (!c.D()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "androidId");
        linkedHashMap.put("caller", str);
        linkedHashMap.put("privacyPassed", String.valueOf(com.xunmeng.pinduoduo.sa.b.a.a()));
        linkedHashMap.put("process", ProcessNameUtil.currentProcessName());
        linkedHashMap.put("emptyType", str2);
        ITracker.PMMReport().customReport(new c.a().q(91108L).l(linkedHashMap).v());
    }
}
