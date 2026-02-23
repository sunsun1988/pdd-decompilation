package com.xunmeng.pinduoduo.app_widget.utils;

import android.app.ActivityManager;
import android.app.Application;
import android.app.NotificationManager;
import android.app.PddActivityThread;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import com.aimi.android.common.build.ServerEnv;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubInfo;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {
    private static long E;
    private static String F;
    private static String G;

    public static PendingIntent d(String str, String str2, int i, String str3, boolean z) {
        return e(str, null, str2, i, null, str3, z, com.pushsdk.a.d);
    }

    private static PendingIntent H(String str, String str2, com.xunmeng.pinduoduo.app_widget.stub.a.a aVar, String str3) {
        int i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lP", "0");
        Intent intent = new Intent();
        Application application = PddActivityThread.getApplication();
        intent.setComponent(new ComponentName(application, "com.xunmeng.pinduoduo.app_widget.WidgetClickService"));
        intent.setPackage(com.xunmeng.pinduoduo.aop_defensor.l.F(application));
        intent.addCategory(str + "_stub_click_action_" + str2);
        intent.putExtra("source_widget_id", str);
        intent.putExtra("click_action_type", aVar.f8043a);
        intent.putExtra("click_action_params", aVar.b);
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra("click_area_type", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("click_id", str2);
        }
        if (Build.VERSION.SDK_INT > 30) {
            i = 67108864;
        } else {
            i = 0;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return com.xunmeng.pinduoduo.aop_defensor.m.d(application, 0, intent, i | 134217728);
        }
        return com.xunmeng.pinduoduo.aop_defensor.m.c(application, 0, intent, i | 134217728);
    }

    private static String K(String str) {
        return new String(Base64.decode(Base64.decode(str, 2), 2));
    }

    public static String a() {
        int myPid;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        try {
            myPid = Process.myPid();
            runningAppProcesses = ((ActivityManager) PddActivityThread.currentApplication().getSystemService("activity")).getRunningAppProcesses();
        } catch (Throwable th) {
            Logger.e("WidgetUtils", th);
        }
        if (runningAppProcesses == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072le", "0");
            return com.pushsdk.a.d;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == myPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return com.pushsdk.a.d;
    }

    public static PendingIntent c(String str, String str2, String str3, int i, String str4, boolean z, com.xunmeng.pinduoduo.app_widget.stub.a.a aVar, String str5) {
        if (aVar == null) {
            return e(str, str2, str3, i, null, str4, z, str5);
        }
        int i2 = aVar.f8043a;
        if (i2 != 2 && i2 != 3) {
            if (i2 != 4) {
                if (i2 != 5) {
                    return e(str, str2, str3, i, null, str4, z, str5);
                }
            } else {
                Logger.logI("WidgetUtils", "no op " + str + " clickid " + str2, "0");
                return null;
            }
        }
        return I(str, str2, str3, i, str4, z, aVar, str5);
    }

    public static void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072n0", "0");
        if (!RomOsUtil.d()) {
            return;
        }
        try {
            Application application = PddActivityThread.getApplication();
            Intent intent = new Intent();
            Logger.logI("WidgetUtils", "fresh ss , p = " + b.c() + ", c = " + h(), "0");
            intent.setComponent(new ComponentName(b.c(), h()));
            intent.setAction("android.intent.action.MAIN");
            intent.addFlags(268468224);
            com.xunmeng.pinduoduo.sa.aop.b.a(application, intent, "com.xunmeng.pinduoduo.app_widget.utils.WidgetUtils#refreshSubScribe");
        } catch (Throwable th) {
            Logger.w("WidgetUtils", th);
        }
    }

    public static boolean y(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pe", "0");
            ShortcutManager shortcutManager = (ShortcutManager) com.xunmeng.pinduoduo.sa.e.c.b(NewBaseApplication.getContext(), ShortcutManager.class, "com.xunmeng.pinduoduo.app_widget.utils.WidgetUtils");
            if (shortcutManager != null) {
                List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(pinnedShortcuts); i++) {
                    ShortcutInfo shortcutInfo = (ShortcutInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(pinnedShortcuts, i);
                    if (shortcutInfo != null && TextUtils.equals(shortcutInfo.getId(), str)) {
                        Logger.logI("WidgetUtils", "exist id == " + str, "0");
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String z(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072pe", "0");
            ShortcutManager shortcutManager = (ShortcutManager) com.xunmeng.pinduoduo.sa.e.c.b(NewBaseApplication.getContext(), ShortcutManager.class, "com.xunmeng.pinduoduo.app_widget.utils.WidgetUtils");
            if (shortcutManager != null) {
                List<ShortcutInfo> pinnedShortcuts = shortcutManager.getPinnedShortcuts();
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(pinnedShortcuts); i++) {
                    ShortcutInfo shortcutInfo = (ShortcutInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(pinnedShortcuts, i);
                    if (shortcutInfo != null && TextUtils.equals(shortcutInfo.getId(), str)) {
                        CharSequence shortLabel = shortcutInfo.getShortLabel();
                        Logger.logI("WidgetUtils", "exist id == " + str + ", sLa == " + ((Object) shortLabel), "0");
                        if (TextUtils.isEmpty(shortLabel)) {
                            return com.pushsdk.a.d;
                        }
                        return shortLabel.toString();
                    }
                }
            }
        }
        return com.pushsdk.a.d;
    }

    public static String A(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && str.contains(str2)) {
            return K(str.replaceAll(str2, str3));
        }
        return com.pushsdk.a.d;
    }

    public static boolean D(String str) {
        if (!com.xunmeng.pinduoduo.app_widget.j.a().s(str) && !com.xunmeng.pinduoduo.app_widget.stub.c.b.r(str)) {
            return false;
        }
        return true;
    }

    private static PendingIntent I(String str, String str2, String str3, int i, String str4, boolean z, com.xunmeng.pinduoduo.app_widget.stub.a.a aVar, String str5) {
        boolean c = com.xunmeng.pinduoduo.sensitive_api.k.c((NotificationManager) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "notification"));
        Logger.logI("WidgetUtils", "notificationManager interceptor == " + c, "0");
        if (!c) {
            return H(str, str2, aVar, str5);
        }
        return e(str, str2, str3, i, null, str4, z, str5);
    }

    private static void J(String str) {
        Map<String, Boolean> al;
        if (!TextUtils.isEmpty(str) && (al = m.b().al()) != null) {
            al.remove(str);
            m.b().ak(al);
        }
    }

    public static boolean b() {
        PowerManager powerManager = (PowerManager) com.xunmeng.pinduoduo.aop_defensor.l.P(PddActivityThread.getApplication(), "power");
        if (powerManager == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lf", "0");
            return true;
        } else if (Build.VERSION.SDK_INT >= 20) {
            return powerManager.isInteractive();
        } else {
            return powerManager.isScreenOn();
        }
    }

    public static PendingIntent e(String str, String str2, String str3, int i, Bundle bundle, String str4, boolean z, String str5) {
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        Intent intent = new Intent();
        if (bundle != null && !bundle.isEmpty()) {
            intent.putExtras(bundle);
        }
        String str6 = str + "_" + str2;
        intent.putExtra("forward_id", str6);
        intent.putExtra("source_widget_id", str);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("click_id", str2);
        }
        if (!TextUtils.isEmpty(str5)) {
            intent.putExtra("click_area_type", str5);
        }
        boolean f = l.f();
        Logger.logI("WidgetUtils", "removeCallGetBizAb == " + f, "0");
        if (!f) {
            intent.putExtra("biz", com.xunmeng.pinduoduo.app_widget.stub.b.a().d(str));
        }
        intent.putExtra("landing_url", str3);
        if (i > 0) {
            Logger.logI("WidgetUtils", "specialJump == " + i, "0");
            intent.putExtra("widget_special_jump", i);
        }
        if (i.F() && com.xunmeng.pinduoduo.aop_defensor.l.R("skip", str4)) {
            intent.putExtra("mrf_skip_page", true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mp", "0");
        }
        Logger.logI("WidgetUtils", " == " + z, "0");
        intent.putExtra("hide_after_click", z);
        intent.addCategory(str6);
        intent.setPackage(com.xunmeng.pinduoduo.aop_defensor.l.F(NewBaseApplication.getContext()));
        intent.setFlags(268435456);
        return com.xunmeng.pinduoduo.market_common_interface.c.a().d().pageForward(intent, true, str, "forward_biz_stub");
    }

    public static void f(String str, Bundle bundle) {
        try {
            com.xunmeng.pinduoduo.app_widget.stub.b.a().f(str, bundle);
        } catch (Exception e) {
            Logger.e("WidgetUtils", "afterClickJump error: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), e);
        }
    }

    public static String h() {
        String c = b.c();
        return c + ".Launcher";
    }

    public static String i() {
        boolean z;
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - E < j.o() * 3600 * 1000) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(F) && z) {
                return G;
            }
            F = com.xunmeng.pinduoduo.basekit.a.b.b().e();
            E = currentTimeMillis;
            String ad = m.b().ad();
            if (!TextUtils.equals(F, ad) && !TextUtils.isEmpty(F)) {
                m.b().ac(F);
                if (!TextUtils.isEmpty(ad)) {
                    G = ad;
                    m.b().aa(G);
                    return G;
                }
                return com.pushsdk.a.d;
            }
            String ab = m.b().ab();
            G = ab;
            return ab;
        }
        return com.pushsdk.a.d;
    }

    public static boolean j(String str) {
        StubInfo g = com.xunmeng.pinduoduo.app_widget.stub.e.g(str);
        if (g != null && g.getSpanX() == 1 && g.getSpanY() == 1) {
            return true;
        }
        return false;
    }

    public static boolean k(String str) {
        StubInfo g = com.xunmeng.pinduoduo.app_widget.stub.e.g(str);
        if (g != null && g.getSpanX() == 2 && g.getSpanY() == 1) {
            return true;
        }
        return false;
    }

    public static boolean l(String str) {
        StubInfo g = com.xunmeng.pinduoduo.app_widget.stub.e.g(str);
        if (g != null && g.getSpanX() == 4 && g.getSpanY() == 1) {
            return true;
        }
        return false;
    }

    public static void m() {
        boolean g = l.g();
        Logger.logI("WidgetUtils.ManualDeal", "initGuideTimes enableDealManualAddAb == " + g, "0");
        if (RomOsUtil.a() && g) {
            Map<String, Long> ah = m.b().ah();
            Logger.logI("WidgetUtils.ManualDeal", "initGuideTimes lastGuideTimeMap == " + ah, "0");
            if (ah == null) {
                HashMap<String, String> k = com.xunmeng.pinduoduo.app_widget.stub.b.a().k();
                Logger.logI("WidgetUtils.ManualDeal", "initGuideTimes edMap == " + k, "0");
                HashMap hashMap = new HashMap();
                for (String str : k.keySet()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, Long.valueOf(System.currentTimeMillis()));
                }
                m.b().ag(hashMap);
            }
        }
    }

    public static void o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, Long> ah = m.b().ah();
        if (ah == null) {
            ah = new HashMap<>();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(ah, str, Long.valueOf(System.currentTimeMillis()));
        m.b().ag(ah);
    }

    public static boolean p(String str) {
        boolean z;
        Map<String, Boolean> aj = m.b().aj();
        if (aj != null && com.xunmeng.pinduoduo.aop_defensor.l.h(aj, str) != null) {
            z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(aj, str));
        } else {
            z = false;
        }
        Logger.logI("WidgetUtils.ManualDeal", "id == " + str + ", hasAddRecord == " + z, "0");
        return z;
    }

    public static boolean q(String str) {
        boolean z;
        long j;
        long j2;
        Map<String, Boolean> al = m.b().al();
        Map<String, Long> ah = m.b().ah();
        Logger.logI("WidgetUtils.ManualDeal", "guideTimeMap == " + al, "0");
        Logger.logI("WidgetUtils.ManualDeal", "set pAddFlagMap == " + al, "0");
        if (al == null) {
            al = new HashMap<>();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(al, str) != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nu", "0");
            z = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(al, str));
        } else {
            boolean z2 = true;
            if (ah != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.h(ah, str) != null) {
                    j = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.h(ah, str));
                } else {
                    j = 0;
                }
                String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(com.xunmeng.pinduoduo.app_widget.stub.b.a().k(), str);
                if (TextUtils.isEmpty(str2)) {
                    j2 = com.xunmeng.pinduoduo.aop_defensor.h.d(str2);
                } else {
                    j2 = 0;
                }
                Logger.logI("WidgetUtils.ManualDeal", "id == " + str + ", guideTime == " + j, "0");
                Logger.logI("WidgetUtils.ManualDeal", "id == " + str + ", lastAddTime == " + j2, "0");
                if (j != 0 && j2 - j <= l.h()) {
                    z2 = false;
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(al, str, Boolean.valueOf(z2));
            m.b().ak(al);
            z = z2;
        }
        Logger.logI("WidgetUtils.ManualDeal", "id == " + str + ", isPAdd == " + z, "0");
        return z;
    }

    public static void r(String str, int i) {
        if (l.j()) {
            long an = m.b().an();
            if (an < 0 || System.currentTimeMillis() - an > l.l()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072o4", "0");
                m.b().am();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "widgetId", str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, String.valueOf(i));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "newAddCheck", String.valueOf(l.o()));
                k.a(10054, "p_add_refresh", hashMap);
            }
        }
    }

    public static void s(String str, int i) {
        if (l.k()) {
            long ap = m.b().ap();
            if (ap < 0 || System.currentTimeMillis() - ap > l.m()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072oC", "0");
                m.b().ao();
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "widgetId", str);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, String.valueOf(i));
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "newAddCheck", String.valueOf(l.o()));
                k.a(10055, "p_add_refresh", hashMap);
            }
        }
    }

    public static boolean t(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean g = l.g();
        Logger.logI("WidgetUtils.ManualDeal", "enableDealManualAddAb == " + g, "0");
        if (!RomOsUtil.a() || !g || !p(str) || !q(str)) {
            return false;
        }
        return true;
    }

    public static void u(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        boolean n = l.n();
        if (v("clearPFlags") && n) {
            Map<String, Long> ah = m.b().ah();
            if (ah != null) {
                ah.remove(str);
                m.b().ag(ah);
            }
            Map<String, Boolean> aj = m.b().aj();
            if (aj != null) {
                aj.remove(str);
                m.b().ai(aj);
            }
            J(str);
        }
    }

    public static boolean v(String str) {
        boolean g = l.g();
        Logger.logI("WidgetUtils.ManualDeal", str + " call p open enableDealManualAddAb == " + g, "0");
        if (RomOsUtil.a() && g) {
            return true;
        }
        return false;
    }

    public static boolean w(Context context, String str) {
        int[] x = x(context, str);
        if (x != null && x.length > 0) {
            return true;
        }
        return false;
    }

    public static int[] x(Context context, String str) {
        try {
            return AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context.getPackageName(), str));
        } catch (Exception e) {
            Logger.e("WidgetUtils", e);
            return null;
        }
    }

    public static String B() {
        return "water";
    }

    public static int C() {
        return 99;
    }

    public static String n() {
        return "WTI";
    }
}
