package com.xunmeng.pinduoduo.shake.c;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static Map<String, String> f20679a;

    private static Map<String, String> c() {
        if (f20679a == null) {
            f20679a = (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.apollo.a.l().y("operation.shake_gray_monitor", null), new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.shake.c.a_3$1
            });
        }
        return f20679a;
    }

    public static String b() {
        Map<String, String> c = c();
        String str = com.pushsdk.a.d;
        if (c != null) {
            for (Map.Entry<String, String> entry : c().entrySet()) {
                if (com.xunmeng.pinduoduo.apollo.a.l().s(entry.getKey(), false)) {
                    if (TextUtils.isEmpty(str)) {
                        str = entry.getValue();
                    } else {
                        str = str + "_" + entry.getValue();
                    }
                }
            }
        }
        return str;
    }
}
