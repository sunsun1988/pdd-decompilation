package com.xunmeng.pinduoduo.popup.u;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static float a() {
        float f = 0.8064516f;
        if (ScreenUtil.getDisplayWidth() / ScreenUtil.getDisplayHeight() > 0.8064516f) {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("ui.popup_init_ratio", "0");
            if (com.xunmeng.pinduoduo.aop_defensor.h.e(y) != 0.0f) {
                f = com.xunmeng.pinduoduo.aop_defensor.h.e(y);
            }
            return Math.min(ScreenUtil.getDisplayHeight() / ScreenUtil.getDisplayWidth(), f);
        }
        return 1.0f;
    }
}
