package com.xunmeng.pinduoduo.pay_core;

import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static String f18892a = "DUODUOPAY";
    public static String b = "ALIPAY";
    public static String c = "WEIXIN_CREDIT";
    public static String d = "WEIXIN";
    public static String e = "ALIPAY_CREDIT";

    public static String f(int i) {
        if (i != 2) {
            if (i != 5) {
                if (i != 10) {
                    if (i != 12) {
                        if (i != 17) {
                            return null;
                        }
                        return e;
                    }
                    return c;
                }
                return f18892a;
            }
            return b;
        }
        return d;
    }

    public static boolean g(String str) {
        if (!l.S(b, str) && !l.S(c, str) && !l.S(d, str) && !l.S(e, str)) {
            return false;
        }
        return true;
    }
}
