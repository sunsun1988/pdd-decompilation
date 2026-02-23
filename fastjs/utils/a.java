package com.xunmeng.pinduoduo.fastjs.utils;

import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static boolean a() {
        if (b()) {
            return com.xunmeng.pinduoduo.app_status.c.a();
        }
        return AppUtils.a(NewBaseApplication.getContext());
    }

    private static boolean b() {
        return com.xunmeng.pinduoduo.aop_defensor.h.g(com.xunmeng.pinduoduo.arch.config.m.j().y("ab_enable_is_app_foreground_by_lifecycle", "false"));
    }
}
