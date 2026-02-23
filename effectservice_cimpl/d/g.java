package com.xunmeng.pinduoduo.effectservice_cimpl.d;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static String a(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("effect.")) {
            return "effect.service." + str;
        }
        return str;
    }
}
