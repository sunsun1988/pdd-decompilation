package com.xunmeng.pinduoduo.g;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pinduoduo.f.a.b {
    @Override // com.xunmeng.pinduoduo.f.a.b
    public String a() {
        String c = l.c();
        Logger.logI("UpgradeTrackerImpl", "checkPrePkgType: " + c, "0");
        return c;
    }

    @Override // com.xunmeng.pinduoduo.f.a.b
    public String b(String str) {
        return l.d(str);
    }

    @Override // com.xunmeng.pinduoduo.f.a.b
    public String c(String str) {
        return l.e(str);
    }
}
