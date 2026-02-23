package com.xunmeng.pinduoduo.minos.v2.task;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static a a(String str) {
        Class<? extends a> b = d.b(str);
        if (b == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000741b\u0005\u0007%s", "0", str);
            return null;
        }
        try {
            return b.newInstance();
        } catch (Throwable th) {
            Logger.e("Minos.TaskFactory", "catch throwable when instance task", th);
            return null;
        }
    }
}
