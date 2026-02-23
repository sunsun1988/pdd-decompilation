package com.xunmeng.pinduoduo.app_push_base.utils;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean a() {
        if (AbTest.instance().isFlowControl("ab_push_app_status_fix_6180", true)) {
            return com.xunmeng.pinduoduo.app_status.c.a();
        }
        return AppUtils.a(NewBaseApplication.getContext());
    }
}
