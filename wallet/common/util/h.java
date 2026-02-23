package com.xunmeng.pinduoduo.wallet.common.util;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f25661a = {4, 4, 4, 4, 4};
    public static final int[] b = {3, 4, 4};
    public static final int[] c = {3, 3, 4, 4, 4};

    public static String d(String str, int[] iArr) {
        return e(str, " ", iArr);
    }

    public static String e(String str, String str2, int[] iArr) {
        if (!TextUtils.isEmpty(str) && iArr != null && iArr.length != 0 && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder(com.xunmeng.pinduoduo.aop_defensor.l.l(str).replaceAll(" ", com.pushsdk.a.d));
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str2);
            int length = iArr.length;
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                int b2 = i + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i2);
                if (b2 >= sb.length()) {
                    break;
                }
                sb.insert(b2, str2);
                i = b2 + m;
            }
            return sb.toString();
        } else if (str == null) {
            return com.pushsdk.a.d;
        } else {
            return str;
        }
    }
}
