package com.xunmeng.pinduoduo.mall.apm;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a(Map map, Object obj) {
        Object h = l.h(map, obj);
        if (h instanceof String) {
            return (String) h;
        }
        return null;
    }
}
