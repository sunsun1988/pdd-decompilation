package com.xunmeng.pinduoduo.app;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class l {
    public static String a(String str) {
        if (!com.aimi.android.common.build.a.s) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char c = 65535;
        switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str)) {
            case 1337403678:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("com.xunmeng.pinduoduo:p0", str)) {
                    c = 0;
                    break;
                }
                break;
            case 1337403679:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("com.xunmeng.pinduoduo:p1", str)) {
                    c = 1;
                    break;
                }
                break;
            case 1337403680:
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("com.xunmeng.pinduoduo:p2", str)) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    return str;
                }
                return "com.xunmeng.pinduoduo:support";
            }
            return "com.xunmeng.pinduoduo:lifecycle";
        }
        return "com.xunmeng.pinduoduo:titan";
    }
}
