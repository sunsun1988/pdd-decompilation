package com.xunmeng.pinduoduo.friend.i;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static boolean a(String str) {
        if (!TextUtils.equals("active", str) && TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }
}
