package com.xunmeng.pinduoduo.sku.n;

import android.widget.TextView;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w {
    public static String a(String str, TextView textView, int i, int i2) {
        if (((int) textView.getPaint().measureText(str)) < i) {
            return str;
        }
        String str2 = "..." + com.xunmeng.pinduoduo.aop_defensor.i.a(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - i2);
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - i2);
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(b);
        while (true) {
            if (((int) textView.getPaint().measureText(b + str2)) < i || m < 1) {
                break;
            }
            if (m <= com.xunmeng.pinduoduo.aop_defensor.l.m(b)) {
                b = com.xunmeng.pinduoduo.aop_defensor.i.b(b, 0, m);
            }
            m--;
        }
        return b + str2;
    }

    public static int b(String str, TextView textView, int i) {
        if (((int) textView.getPaint().measureText(str)) >= i) {
            for (int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str); ((int) textView.getPaint().measureText(str)) >= i && m >= 1; m--) {
                if (m <= com.xunmeng.pinduoduo.aop_defensor.l.m(str)) {
                    str = com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m);
                }
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.m(str);
    }
}
