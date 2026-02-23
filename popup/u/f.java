package com.xunmeng.pinduoduo.popup.u;

import android.content.Context;
import android.support.v4.app.Fragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    public static Map<String, String> c(Context context) {
        if (context instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) context).getPageContext();
        }
        return new HashMap();
    }

    public static Map<String, String> d(Fragment fragment) {
        if (fragment instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) fragment).getPageContext();
        }
        return new HashMap();
    }

    public static String a(Context context) {
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(c(context), "page_sn");
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static String b(Fragment fragment) {
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(d(fragment), "page_sn");
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static String e(com.aimi.android.common.interfaces.c cVar) {
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(cVar.getPageContext(), "page_sn");
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static String f(com.xunmeng.pinduoduo.popup.highlayer.b bVar) {
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(bVar.i(), "page_sn");
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }
}
