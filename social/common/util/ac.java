package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ac {
    private static final Integer e = 1000000;
    private static final Integer f = 10000;

    public static String a() {
        return "b" + TimeStamp.getRealLocalTime() + StringUtil.get32UUID();
    }

    public static String c(List<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (!TextUtils.isEmpty(str)) {
                sb.append("\"" + str + "\"");
                if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                    sb.append(",");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static String d(List<Integer> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            Integer num = (Integer) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (num != null) {
                sb.append(num);
                if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                    sb.append(",");
                }
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static String b(String str, String str2, int i) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        char[] p = com.xunmeng.pinduoduo.aop_defensor.l.p(str);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            z = true;
            if (i2 < p.length) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.f(p, i2) < 128) {
                    i3++;
                } else {
                    i3 += 2;
                }
                i4++;
                if (i3 >= i && i2 < p.length - 1) {
                    break;
                }
                i2++;
            } else {
                z = false;
                break;
            }
        }
        String b = com.xunmeng.pinduoduo.aop_defensor.i.b(str, str.offsetByCodePoints(0, 0), str.offsetByCodePoints(0, Math.min(i4, str.codePointCount(0, com.xunmeng.pinduoduo.aop_defensor.l.m(str)))));
        if (z && !com.xunmeng.pinduoduo.aop_defensor.l.R(b, str)) {
            return b + str2;
        }
        return b;
    }
}
