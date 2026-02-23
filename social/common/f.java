package com.xunmeng.pinduoduo.social.common;

import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final int f21824a = ScreenUtil.dip2px(65.0f);
    private static final int e = ScreenUtil.dip2px(50.0f);
    private static final int f = ScreenUtil.dip2px(66.0f);
    private static final int g = ScreenUtil.dip2px(80.0f);
    private static final int h = ScreenUtil.dip2px(65.0f);
    private static final int i = ScreenUtil.dip2px(96.0f);
    public static final int b = ScreenUtil.dip2px(55.0f);

    public static int c(boolean z, boolean z2, boolean z3) {
        return d(z, z2, z3, 1);
    }

    public static int d(boolean z, boolean z2, boolean z3, int i2) {
        if (z) {
            if (z3) {
                if (i2 != 107 && i2 != 403) {
                    if (z2) {
                        return i;
                    }
                    return g;
                }
                return h;
            } else if (z2) {
                return f;
            } else {
                return e;
            }
        }
        return 0;
    }
}
