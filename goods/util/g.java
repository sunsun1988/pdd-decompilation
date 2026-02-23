package com.xunmeng.pinduoduo.goods.util;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static String a(String str) {
        char c;
        String str2;
        int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        if (i != -295144627) {
            if (i != 378669921) {
                if (i == 1780781786 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods.config_group")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods.config_favorite")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "goods.config_single")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    str2 = com.pushsdk.a.d;
                } else {
                    str2 = "ll_wings";
                }
            } else {
                str2 = "fl_newbee";
            }
        } else {
            str2 = "ll_ig";
        }
        return com.xunmeng.pinduoduo.apollo.a.l().y(str, str2);
    }
}
