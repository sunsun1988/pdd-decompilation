package com.xunmeng.pinduoduo.apm.init;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class k implements com.xunmeng.pinduoduo.apm.b.c {
    @Override // com.xunmeng.pinduoduo.apm.b.c
    public void a(ExceptionBean exceptionBean) {
        long uptimeMillis = SystemClock.uptimeMillis();
        PddPapmHelper.E(exceptionBean);
        long uptimeMillis2 = SystemClock.uptimeMillis();
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.PddPamCrashCallback", "cost " + (uptimeMillis2 - uptimeMillis) + "ms.");
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.c
    public Map b() {
        return com.xunmeng.pinduoduo.apm.common.b.d.a(this);
    }

    @Override // com.xunmeng.pinduoduo.apm.common.b.c
    public Map d(Throwable th) {
        return com.xunmeng.pinduoduo.apm.common.b.d.b(this, th);
    }

    @Override // com.xunmeng.pinduoduo.apm.b.c
    public void c() {
        com.xunmeng.pinduoduo.apm.b.d.a(this);
    }
}
