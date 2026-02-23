package com.xunmeng.pinduoduo.z.a.a;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f implements cc.suitalk.ipcinvoker.tools.a.a {
    @Override // cc.suitalk.ipcinvoker.tools.a.a
    public void a(int i, String str, String str2, Object... objArr) {
        switch (i) {
            case 2:
                Logger.logV(str, str2, "0", objArr);
                return;
            case 3:
                Logger.logD(str, str2, "0", objArr);
                return;
            case 4:
                Logger.logI(str, str2, "0", objArr);
                return;
            case 5:
                Logger.logW(str, str2, "0", objArr);
                return;
            case 6:
                Logger.logE(str, str2, "0", objArr);
                return;
            case 7:
                Logger.logE(str, str2, "0", objArr);
                return;
            default:
                return;
        }
    }
}
