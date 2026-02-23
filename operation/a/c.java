package com.xunmeng.pinduoduo.operation.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(String str, Throwable th) {
        Logger.e(str, "operation module caught throwable", th);
        com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
        if (!a.f18618a) {
            return;
        }
        throw new RuntimeException(th);
    }
}
