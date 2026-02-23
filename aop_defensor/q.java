package com.xunmeng.pinduoduo.aop_defensor;

import android.net.Uri;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class q {
    public static String a(Uri uri, String str) {
        if (uri != null && str != null) {
            try {
                return uri.getQueryParameter(str);
            } catch (UnsupportedOperationException e) {
                com.xunmeng.pinduoduo.aop_defensor.report.a.a(108, "Uri.getQueryParameter(String key) throw UnsupportedOperationException.", e);
                return com.pushsdk.a.d;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.report.a.a(101, "Uri.getQueryParameter(String key) throw NullPointerException.", new NullPointerException("Uri.getQueryParameter(String key) throw NullPointerException."));
        return com.pushsdk.a.d;
    }
}
