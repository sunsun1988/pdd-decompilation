package com.xunmeng.pinduoduo.c;

import com.xunmeng.core.config.Configuration;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean a() {
        if (!com.xunmeng.pinduoduo.e.e.c("ab_anti_recognition_on_vivo_62700", false) && !g()) {
            return false;
        }
        return true;
    }

    public static boolean b() {
        if (!com.xunmeng.pinduoduo.e.e.c("ab_anti_recognition_on_oppo_62900", false) && !g()) {
            return false;
        }
        return true;
    }

    public static boolean c() {
        if (!com.xunmeng.pinduoduo.e.e.c("ab_anti_recognition_on_miui_62700", false) && !g()) {
            return false;
        }
        return true;
    }

    public static boolean d() {
        if (!com.xunmeng.pinduoduo.e.e.c("ab_anti_Light_Start_App_64400", false) && !g()) {
            return false;
        }
        return true;
    }

    public static boolean f() {
        if (!com.xunmeng.pinduoduo.e.e.c("ab_anti_harmony_recognition_64600", false) && !g()) {
            return false;
        }
        return true;
    }

    public static String e() {
        return Configuration.getInstance().getConfiguration("sensitive_api.light_start_app_services_6440", "com.wpengapp.lightstart/.service.AccService");
    }

    private static boolean g() {
        return !com.aimi.android.common.build.a.Y();
    }
}
