package com.xunmeng.pinduoduo.lego.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.m2.core.at;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static f a(String str) {
        int i;
        long currentTimeMillis = System.currentTimeMillis();
        if (b(str) && l.m(str) >= 10) {
            int i2 = 0;
            try {
                i = Integer.valueOf(i.b(str, 2, 10), 16).intValue();
            } catch (Exception unused) {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoM2BundleReader", "configLength is invalid");
                i = 0;
            }
            if (i > 0) {
                int i3 = i + 10;
                String b = i.b(str, 10, i3);
                String a2 = i.a(str, i3);
                String[] k = l.k(b, " ");
                f fVar = new f();
                while (true) {
                    int i4 = i2 + 2;
                    if (i4 < k.length) {
                        int q = at.q(l.p(k[i2]));
                        int q2 = at.q(l.p(k[i2 + 1]));
                        int q3 = at.q(l.p(k[i4]));
                        if (q3 > l.m(a2)) {
                            PLog.logW(com.pushsdk.a.d, "\u0005\u00073Mw", "0");
                            return null;
                        }
                        fVar.i(q, i.b(a2, q2, q3));
                        i2 += 3;
                    } else {
                        long currentTimeMillis2 = System.currentTimeMillis();
                        PLog.logI("LegoM2BundleReader", "M2BundleModel read cost " + (currentTimeMillis2 - currentTimeMillis), "0");
                        return fVar;
                    }
                }
            }
        }
        return null;
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str) || l.m(str) < 2) {
            return false;
        }
        return l.R("m2", i.b(str, 0, 2));
    }
}
