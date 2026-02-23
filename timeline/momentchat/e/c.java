package com.xunmeng.pinduoduo.timeline.momentchat.e;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.text.DecimalFormat;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {
    public static String a(String str) {
        boolean z;
        int indexOf = str.indexOf(".");
        if (indexOf != -1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String d = d(str);
            if (l.m(d) > 6) {
                d = i.b(d, 0, 6);
            }
            PLog.logI("Pdd.RedPackageInputHelper", d, "0");
            return d;
        }
        String b = i.b(str, 0, indexOf);
        String a2 = i.a(str, indexOf + 1);
        if (l.m(a2) > 2) {
            a2 = i.b(a2, 0, 2);
        }
        if (TextUtils.isEmpty(b)) {
            b = "0";
        }
        String d2 = d(b);
        if (l.m(d2) > 6) {
            d2 = i.b(d2, 0, 6);
        }
        PLog.logI("Pdd.RedPackageInputHelper", d2 + "." + a2, "0");
        return d2 + "." + a2;
    }

    public static String b(double d) {
        return c(Math.floor(d * 100.0d) / 100.0d);
    }

    public static String c(double d) {
        return new DecimalFormat("0.00").format(d);
    }

    private static String d(String str) {
        while (l.m(str) > 1 && str.charAt(0) == '0') {
            str = i.a(str, 1);
        }
        return str;
    }
}
