package com.xunmeng.pinduoduo.app_push_base;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static boolean a() {
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.x("notification.skip_all_limit"))) {
            return true;
        }
        return false;
    }

    public static Long b() {
        boolean z;
        long realLocalTimeV2;
        if (com.xunmeng.pinduoduo.bridge.a.e() && p.g(com.xunmeng.pinduoduo.bridge.a.x("notification.use_local_time"))) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            realLocalTimeV2 = System.currentTimeMillis();
        } else {
            realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        }
        return Long.valueOf(realLocalTimeV2);
    }
}
