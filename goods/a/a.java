package com.xunmeng.pinduoduo.goods.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final Map<String, Boolean> g = new ConcurrentHashMap();
    private static final Map<String, String> h = new ConcurrentHashMap();

    public static boolean a(String str, boolean z) {
        return b(str, z, true);
    }

    public static boolean b(String str, boolean z, boolean z2) {
        return d(str, z, z2, false);
    }

    public static String c(String str, String str2) {
        return e(str, str2, true);
    }

    public static boolean d(String str, boolean z, boolean z2, boolean z3) {
        Boolean valueOf;
        Boolean valueOf2;
        if (!z2) {
            if (z3) {
                valueOf2 = Boolean.valueOf(AbTest.instance().getGrayValue(str, z));
            } else {
                valueOf2 = Boolean.valueOf(AbTest.instance().isFlowControl(str, z));
            }
            Logger.logI("GoodsDetail.AbControl", str + " : " + valueOf2, "0");
            return p.g(valueOf2);
        }
        Map<String, Boolean> map = g;
        Boolean bool = (Boolean) l.h(map, str);
        if (bool == null) {
            if (z3) {
                valueOf = Boolean.valueOf(AbTest.instance().getGrayValue(str, z));
            } else {
                valueOf = Boolean.valueOf(AbTest.instance().isFlowControl(str, z));
            }
            bool = valueOf;
            Logger.logI("GoodsDetail.AbControl", str + " : " + bool, "0");
            l.I(map, str, bool);
        }
        return p.g(bool);
    }

    public static String e(String str, String str2, boolean z) {
        if (!z) {
            String expValue = AbTest.instance().getExpValue(str, str2);
            Logger.logI("GoodsDetail.AbControl", str + " : " + expValue, "0");
            return expValue;
        }
        Map<String, String> map = h;
        String str3 = (String) l.h(map, str);
        if (str3 == null) {
            String expValue2 = AbTest.instance().getExpValue(str, str2);
            Logger.logI("GoodsDetail.AbControl", str + " : " + expValue2, "0");
            l.I(map, str, expValue2);
            return expValue2;
        }
        return str3;
    }

    public static void f() {
        g.clear();
    }
}
