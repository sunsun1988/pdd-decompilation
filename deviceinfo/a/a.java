package com.xunmeng.pinduoduo.deviceinfo.a;

import java.math.BigDecimal;
import java.text.DecimalFormat;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static String a(long j, int i) {
        int i2 = i * i;
        int i3 = i2 * i;
        if (j / i3 > 0) {
            DecimalFormat decimalFormat = new DecimalFormat("#.##");
            return com.pushsdk.a.d + decimalFormat.format(((float) j) / i3) + "GB";
        } else if (j / i2 > 0) {
            DecimalFormat decimalFormat2 = new DecimalFormat("#.##");
            return com.pushsdk.a.d + decimalFormat2.format(((float) j) / i2) + "MB";
        } else {
            long j2 = j / i;
            if (j2 > 0) {
                return com.pushsdk.a.d + j2 + "KB";
            }
            return com.pushsdk.a.d + j + "B";
        }
    }

    public static double b(double d, int i) {
        return new BigDecimal(d).setScale(i, 4).doubleValue();
    }
}
