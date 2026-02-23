package com.xunmeng.pinduoduo.review.utils;

import android.text.TextUtils;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static String f19891a = "^(\r|\n|\\s)+$";
    public static String b = "(\r|\n)*";
    private static int f = 5;

    public static boolean c(String str) {
        return !Pattern.matches(f19891a, str);
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return Pattern.compile(b).matcher(str).replaceAll(com.pushsdk.a.d);
    }

    public static String e(String str) {
        int i;
        char charAt;
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 < com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
            char charAt2 = str.charAt(i2);
            if (charAt2 != '\n' && charAt2 != '\r') {
                int i5 = i4;
                i = i3 + 1;
                i3 = i5;
            } else {
                int i6 = i3 - i4;
                int i7 = i2 + 1;
                while (i7 < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && ((charAt = str.charAt(i7)) == '\n' || charAt == '\r')) {
                    i7++;
                }
                if (i2 != 0 && i7 != com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                    i2 = i7 - 1;
                    if (i6 >= f) {
                        sb.append('\n');
                    }
                    i = i3;
                } else {
                    i2 = i7 - 1;
                    i4 = i3;
                    i2++;
                }
            }
            sb.append(charAt2);
            int i8 = i;
            i4 = i3;
            i3 = i8;
            i2++;
        }
        return sb.toString();
    }
}
