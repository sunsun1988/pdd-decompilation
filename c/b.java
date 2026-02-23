package com.xunmeng.pinduoduo.c;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements g {
    @Override // com.xunmeng.pinduoduo.c.g
    public boolean a() {
        try {
            com.xunmeng.pinduoduo.pdd_bandage.c.b.a(Class.forName("com.android.internal.policy.DecorView"), "IS_HITOUCH_SUPPORT").set(null, false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Uc", "0");
        } catch (Throwable th) {
            Logger.e("AntiRecognition", th);
        }
        return false;
    }
}
