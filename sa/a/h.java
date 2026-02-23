package com.xunmeng.pinduoduo.sa.a;

import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    public static boolean a() {
        if (com.aimi.android.common.build.b.i()) {
            return !com.aimi.android.common.g.c.f().g();
        }
        return AppUtils.a(NewBaseApplication.getContext());
    }
}
