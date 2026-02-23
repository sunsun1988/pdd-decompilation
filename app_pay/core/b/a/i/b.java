package com.xunmeng.pinduoduo.app_pay.core.b.a.i;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import com.xunmeng.pinduoduo.app_pay.g;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(Activity activity, String str, b.InterfaceC0409b interfaceC0409b) {
        if (g.g(activity, "com.unionpay")) {
            if (com.xunmeng.pinduoduo.auth_pay.a.a.a(activity, str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072by", "0");
                if (interfaceC0409b != null) {
                    interfaceC0409b.a(b.a.g());
                    return false;
                }
                return false;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072bz", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h());
                return false;
            }
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072bA", "0");
        if (interfaceC0409b != null) {
            interfaceC0409b.a(b.a.h().i(4));
            return false;
        }
        return false;
    }

    public b(int i) {
        super(i);
    }
}
