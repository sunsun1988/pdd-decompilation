package com.xunmeng.pinduoduo.sensitive_api_impl.h;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static boolean a(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "02:00:00:00:00:00")) {
            return false;
        }
        return true;
    }
}
