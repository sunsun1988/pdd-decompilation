package com.xunmeng.pinduoduo.favbase.n;

import android.text.TextPaint;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class z {
    public static String a(TextPaint textPaint, String str, float f) {
        if (f <= 0.0f) {
            return com.pushsdk.a.d;
        }
        float measureText = textPaint.measureText(str);
        if (measureText <= f) {
            return str;
        }
        int m = (int) (f / (measureText / com.xunmeng.pinduoduo.aop_defensor.l.m(str)));
        if (m < 1 || m >= com.xunmeng.pinduoduo.aop_defensor.l.m(str) || textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 1)) > f) {
            return com.pushsdk.a.d;
        }
        int i = m + 1;
        boolean z = true;
        while (i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i)) <= f) {
            m++;
            i++;
            z = false;
        }
        if (z) {
            int i2 = m;
            while (true) {
                if (m > 0) {
                    i2--;
                    if (textPaint.measureText(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m)) <= f) {
                        m = i2 + 1;
                        break;
                    }
                    m--;
                } else {
                    m = i2;
                    break;
                }
            }
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, m);
    }
}
