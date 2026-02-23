package com.xunmeng.pinduoduo.effectservice.d;

import com.xunmeng.pinduoduo.effectservice.service.c;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class a {
    private final com.xunmeng.pinduoduo.effectservice.service.b d = c.a();

    public static a a() {
        return new a();
    }

    public int b() {
        return this.d.requestChangeFaceAuth();
    }

    public String c(int i) {
        return this.d.getWhiteResourceLocalPath(i);
    }
}
