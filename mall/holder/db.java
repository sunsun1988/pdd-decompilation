package com.xunmeng.pinduoduo.mall.holder;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class db {
    private static final int b = ScreenUtil.dip2px(2.0f);
    private static final int c = ScreenUtil.dip2px(3.0f);
    private static final int d = ScreenUtil.dip2px(74.0f);
    private static Integer e = null;
    private static Integer f = null;

    public static int a() {
        if (e == null) {
            e = Integer.valueOf(d + b + ((ScreenUtil.getDisplayWidth() - c) / 2));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.b(e);
    }
}
