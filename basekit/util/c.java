package com.xunmeng.pinduoduo.basekit.util;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static String a(String str) {
        com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("ut", true, "HX");
        String b = d.b("key_last_app_version");
        String b2 = d.b("key_now_app_version");
        if (TextUtils.isEmpty(str)) {
            return b;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, b2)) {
            return b;
        }
        d.putString("key_last_app_version", b2);
        d.putString("key_now_app_version", str);
        return b2;
    }
}
