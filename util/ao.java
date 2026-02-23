package com.xunmeng.pinduoduo.util;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ao {
    public static Map<String, String> a(String str, Map<String, String> map, Map<String, String> map2) {
        Map<String, String> a2 = com.xunmeng.pinduoduo.basekit.util.r.a(str, false);
        for (Map.Entry<String, String> entry : a2.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                if (key.startsWith("_x_")) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, key, value);
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("msgid", key) || com.xunmeng.pinduoduo.aop_defensor.l.R("refer_share_id", key) || key.startsWith("_ex_")) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map2, key, value);
                }
            }
        }
        return a2;
    }
}
