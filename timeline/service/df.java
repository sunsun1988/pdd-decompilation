package com.xunmeng.pinduoduo.timeline.service;

import com.aimi.android.common.http.HttpCall;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class df {
    public static HttpCall.Builder a() {
        return HttpCall.get().method("POST").header(com.xunmeng.pinduoduo.aj.c.b());
    }
}
