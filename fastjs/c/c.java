package com.xunmeng.pinduoduo.fastjs.c;

import com.aimi.android.common.util.n;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends b {
    public static final String g;
    public static final String h;

    static {
        String str;
        String str2;
        if (n.j()) {
            str = "com.xunmeng.pinduoduo.meco.arm64flat";
        } else {
            str = "com.xunmeng.pinduoduo.meco.arm32flat";
        }
        g = str;
        if (n.j()) {
            str2 = "arm64flat";
        } else {
            str2 = "arm32flat";
        }
        h = str2;
    }

    public c() {
        String str = g;
        b(str);
        String str2 = h;
        c(str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073o0\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
    }

    @Override // com.xunmeng.pinduoduo.fastjs.c.b
    public boolean f() {
        return true;
    }
}
