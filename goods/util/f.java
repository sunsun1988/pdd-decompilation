package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    public static String a(String str, float f) {
        if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.util.r.d(str) && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 9 && f >= 0.0f && f <= 1.0f) {
            int i = (int) (f * 255.0f);
            StringBuilder sb = new StringBuilder("#");
            int i2 = i / 16;
            if (i2 < 10) {
                sb.append(i2);
            } else {
                sb.append((char) ((i2 - 10) + 65));
            }
            int i3 = i % 16;
            if (i3 < 10) {
                sb.append(i3);
            } else {
                sb.append((char) ((i3 - 10) + 65));
            }
            sb.append(com.xunmeng.pinduoduo.aop_defensor.i.a(str, 1));
            if (com.xunmeng.pinduoduo.util.r.d(sb.toString())) {
                return sb.toString();
            }
            return str;
        }
        return str;
    }
}
