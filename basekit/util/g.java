package com.xunmeng.pinduoduo.basekit.util;

import android.content.Context;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    public static int c(float f, int i, int i2) {
        int i3 = (i >> 24) & 255;
        int i4 = (i >> 16) & 255;
        int i5 = (i >> 8) & 255;
        int i6 = i & 255;
        return ((i3 + ((int) ((((i2 >> 24) & 255) - i3) * f))) << 24) | ((i4 + ((int) ((((i2 >> 16) & 255) - i4) * f))) << 16) | ((i5 + ((int) ((((i2 >> 8) & 255) - i5) * f))) << 8) | (i6 + ((int) (f * ((i2 & 255) - i6))));
    }

    public static int a(int i) {
        String hexString = Integer.toHexString(i);
        if (TextUtils.isEmpty(hexString)) {
            return 0;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString) == 6) {
            return com.xunmeng.pinduoduo.aop_defensor.h.a("#" + hexString);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(hexString) >= 6) {
            return 0;
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < 6 - com.xunmeng.pinduoduo.aop_defensor.l.m(hexString); i2++) {
                sb.append("0");
            }
            sb.append(hexString);
            return com.xunmeng.pinduoduo.aop_defensor.h.a("#" + sb.toString());
        }
    }

    public static int b(Context context, float f, int i, int i2) {
        return c(f, context.getResources().getColor(i), context.getResources().getColor(i2));
    }
}
