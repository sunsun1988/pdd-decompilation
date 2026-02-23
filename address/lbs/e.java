package com.xunmeng.pinduoduo.address.lbs;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    public static String d(PageStack pageStack) {
        String str;
        String str2 = pageStack.page_type;
        if (com.xunmeng.pinduoduo.api_router.a.a.a().y().contains(pageStack.page_type)) {
            if (!TextUtils.isEmpty(pageStack.page_url)) {
                str = r.a(pageStack.page_url).getPath();
            } else {
                str = com.pushsdk.a.d;
            }
            if (str != null && str.startsWith("/")) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1);
            }
            return str;
        }
        return str2;
    }

    private static void h(String str, String str2) {
        Logger.logI("Pdd.LocationSceneChecker", "reportSceneIsError.api=" + str + "< scene=" + str2, "0");
        PageStack p = com.xunmeng.pinduoduo.api_router.a.a.a().p();
        if (p != null) {
            String d = d(p);
            HashMap hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "api_name", str);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_path", d);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "scene_name", str2);
            ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30098).B(hashMap).o(103).p("location scene error").F());
        }
    }

    public static boolean a(String str, String str2) {
        if (!AbTest.instance().isFlowControl("ab_location_check_scene_65300", true)) {
            return false;
        }
        if (!TextUtils.isEmpty(str2) && f(str2)) {
            return true;
        }
        h(str, str2);
        return false;
    }

    public static boolean b(String str) {
        if (!TextUtils.isEmpty(str) && f(str)) {
            return true;
        }
        h(null, str);
        return false;
    }

    public static boolean c(String str, int i) {
        if (!TextUtils.isEmpty(str) && g(str, i)) {
            return true;
        }
        return false;
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String path = r.a(str).getPath();
        if (path != null && path.startsWith("/")) {
            return com.xunmeng.pinduoduo.aop_defensor.i.a(path, 1);
        }
        return path;
    }

    private static boolean f(String str) {
        int a2 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(str).b("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"));
        if (a2 != f.a.b) {
            return true;
        }
        Logger.logI("Pdd.LocationSceneChecker", "scene has not register:" + str + ", result = " + a2, "0");
        return false;
    }

    private static boolean g(String str, int i) {
        com.xunmeng.pinduoduo.permission.scene_manager.a a2 = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(str);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    a2.b("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION");
                }
            } else {
                a2.b("android.permission.ACCESS_COARSE_LOCATION");
            }
        } else {
            a2.b("android.permission.ACCESS_FINE_LOCATION");
        }
        int a3 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(a2);
        if (a3 == f.a.d) {
            return true;
        }
        Logger.logI("Pdd.LocationSceneChecker", "scene has not register:" + str + ", result = " + a3, "0");
        return false;
    }
}
