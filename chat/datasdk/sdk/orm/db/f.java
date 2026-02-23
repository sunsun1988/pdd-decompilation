package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public static void a(long j) {
        int i;
        if (j < 100) {
            i = 1;
        } else if (j < 500) {
            i = 2;
        } else if (j < 1000) {
            i = 3;
        } else if (j < 5000) {
            i = 4;
        } else {
            i = 5;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007hi\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Integer.valueOf(i));
    }
}
