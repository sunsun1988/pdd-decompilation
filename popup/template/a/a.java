package com.xunmeng.pinduoduo.popup.template.a;

import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.NavigatorHelper;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static int d;

    public static String a() {
        d++;
        return NavigatorHelper.a().g(d, 3, 1);
    }

    public static void b(String str, ICommonCallBack iCommonCallBack) {
        NavigatorHelper.a().b(str, iCommonCallBack);
    }

    public static void c() {
        NavigatorHelper.a().f();
    }
}
