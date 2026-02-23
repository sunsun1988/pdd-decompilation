package com.xunmeng.pinduoduo.event_impl.g;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.event.h.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.event.h.b
    public void a(String str, String str2) {
        Logger.logI(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.event.h.b
    public void b(String str, String str2, Object... objArr) {
        Logger.logI(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.event.h.b
    public void c(String str, String str2) {
        Logger.logE(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.event.h.b
    public void d(String str, String str2, Object... objArr) {
        Logger.logE(str, str2, "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.event.h.b
    public void e(String str, Throwable th) {
        Logger.e(str, th);
    }
}
