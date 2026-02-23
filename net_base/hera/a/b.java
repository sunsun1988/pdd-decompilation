package com.xunmeng.pinduoduo.net_base.hera.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static String b(Map<String, String> map) {
        String str;
        String str2;
        if (map == null || map.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry != null) {
                if (entry.getKey() != null) {
                    str = entry.getKey();
                } else {
                    str = com.pushsdk.a.d;
                }
                if (entry.getValue() != null) {
                    str2 = entry.getValue();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (!l.S("AccessToken", str) && !l.S("lat", str)) {
                    sb.append(str);
                    sb.append("=");
                    sb.append(str2);
                    sb.append(",");
                } else {
                    sb.append(str);
                    sb.append("=");
                    sb.append(a(str2));
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        int m = l.m(str);
        if (m <= 6) {
            return "******";
        }
        return "******" + i.b(str, 6, m);
    }
}
