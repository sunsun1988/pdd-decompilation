package com.xunmeng.pinduoduo.effect.e_component.utils;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static String[] a(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\.");
        if (split.length != 3) {
            return null;
        }
        return split;
    }
}
