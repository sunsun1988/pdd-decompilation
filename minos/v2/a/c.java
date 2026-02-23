package com.xunmeng.pinduoduo.minos.v2.a;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static b a(String str) {
        char c;
        int i = l.i(str);
        if (i != -1924981351) {
            if (i != -484139582) {
                if (i == 1196716614 && l.R(str, "second_half_mean")) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(str, "trim_mean")) {
                    c = 2;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "common_mean")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                return new e();
            }
            return new a();
        }
        return new d();
    }
}
