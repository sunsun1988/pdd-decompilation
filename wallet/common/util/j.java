package com.xunmeng.pinduoduo.wallet.common.util;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) < 7) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 3));
        for (int i = 0; i != com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 7; i++) {
            sb.append("*");
        }
        sb.append(com.xunmeng.pinduoduo.aop_defensor.i.a(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 4));
        return sb.toString();
    }

    public static String b(String str, int i) {
        if (str != null && !str.isEmpty() && i >= 1) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) <= i) {
                return str;
            }
            return com.xunmeng.pinduoduo.aop_defensor.i.a(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - i);
        }
        return com.pushsdk.a.d;
    }
}
