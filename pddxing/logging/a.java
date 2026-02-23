package com.xunmeng.pinduoduo.pddxing.logging;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.pddxing.logging.b
    public void a(String str, String str2) {
        PLog.logD(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.pddxing.logging.b
    public void b(String str, String str2) {
        PLog.logE(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.pddxing.logging.b
    public void c(String str, String str2) {
        PLog.logI(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.pddxing.logging.b
    public void d(String str, String str2) {
        PLog.logV(str, str2, "0");
    }

    @Override // com.xunmeng.pinduoduo.pddxing.logging.b
    public void e(String str, String str2) {
        PLog.logW(str, str2, "0");
    }
}
