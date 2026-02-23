package com.xunmeng.pinduoduo.popup.base;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean b() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() || !p.g(com.xunmeng.pinduoduo.bridge.a.y("uni_popup.enable_request_mock", false))) {
            return false;
        }
        if (!com.xunmeng.pinduoduo.bridge.a.k() && !com.xunmeng.pinduoduo.bridge.a.l()) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        if (com.xunmeng.pinduoduo.bridge.a.e() && com.xunmeng.pinduoduo.bridge.a.z("uni_popup.enable_timely_log_v2") == 1) {
            return true;
        }
        return false;
    }

    public static boolean d() {
        if (!com.xunmeng.pinduoduo.bridge.a.e() || !p.g(com.xunmeng.pinduoduo.bridge.a.y("uni_popup.disable_timeout_dismiss", false))) {
            return false;
        }
        return true;
    }

    public static boolean e() {
        if (com.xunmeng.pinduoduo.bridge.a.e() && com.xunmeng.pinduoduo.bridge.a.z("uni_popup.enable_timely_log_v2") == 2) {
            return false;
        }
        if (!com.aimi.android.common.build.a.f883a && !NewAppConfig.c() && !com.xunmeng.pinduoduo.bridge.a.e()) {
            return false;
        }
        return true;
    }

    public static boolean a() {
        return com.xunmeng.pinduoduo.operation.a.a.f18618a;
    }
}
