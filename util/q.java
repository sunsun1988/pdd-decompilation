package com.xunmeng.pinduoduo.util;

import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q {
    public static boolean a(String str, String str2) {
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(com.xunmeng.pinduoduo.aop_defensor.l.l(str)) > 0) {
            return Pattern.compile(str2).matcher(str).matches();
        }
        return false;
    }
}
