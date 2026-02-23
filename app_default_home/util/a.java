package com.xunmeng.pinduoduo.app_default_home.util;

import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean a(List list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            return false;
        }
        return true;
    }

    public static boolean b(Map map, String str) {
        if (map.containsKey(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.h(map, str) instanceof Long;
        }
        return false;
    }
}
