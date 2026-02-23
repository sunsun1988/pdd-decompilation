package com.xunmeng.pinduoduo.operation.jsapi;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static b b;

    public static b a() {
        if (b == null) {
            b = (b) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("operation.js_api_set_shake_action", com.pushsdk.a.d), b.class);
        }
        b bVar = b;
        if (bVar == null) {
            return new b();
        }
        return bVar;
    }
}
