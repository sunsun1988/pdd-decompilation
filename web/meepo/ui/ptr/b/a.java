package com.xunmeng.pinduoduo.web.meepo.ui.ptr.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static int b;

    public static void a(String str, String str2, Object... objArr) {
        if (b > 1) {
            return;
        }
        if (objArr.length > 0) {
            str2 = h.h(str2, objArr);
        }
        Logger.logD(str, str2, "0");
    }
}
