package com.xunmeng.pinduoduo.app_pay.core.b.a.a;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.app_pay.core.b.a.b;
import com.xunmeng.pinduoduo.app_pay.f;
import com.xunmeng.pinduoduo.app_pay.g;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_pay.core.b.a.b {
    @Override // com.xunmeng.pinduoduo.app_pay.core.b.a.b
    public boolean a(final Activity activity, final String str, final b.InterfaceC0409b interfaceC0409b) {
        boolean z;
        boolean g = h.g(e("distribute_to_normal_pay"));
        if (!g && this.c != 17) {
            z = false;
        } else {
            z = true;
        }
        final boolean g2 = h.g(e("alipay_force_web"));
        if (z) {
            Logger.logI("AlipayPaymentSDK", "no delay isDecisionScene: " + g, "0");
            b(activity, str, interfaceC0409b, g2);
        } else {
            f.b("AlipayPaymentSDK#executePay", new Runnable() { // from class: com.xunmeng.pinduoduo.app_pay.core.b.a.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    b.this.b(activity, str, interfaceC0409b, g2);
                }
            }, com.xunmeng.pinduoduo.app_pay.b.b());
        }
        return false;
    }

    public void b(Activity activity, String str, b.InterfaceC0409b interfaceC0409b, boolean z) {
        if (com.xunmeng.pinduoduo.app_pay.a.W() && com.aimi.android.common.build.a.r && !g.g(activity, "com.eg.android.AlipayGphone") && (RomOsUtil.u() || RomOsUtil.o())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072aw", "0");
            if (interfaceC0409b != null) {
                interfaceC0409b.a(b.a.h().i(4));
                return;
            }
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.auth_pay.alipay.b.c(activity, str, z);
        if (interfaceC0409b != null) {
            interfaceC0409b.a(b.a.g().l(hashMap));
        }
    }

    public b(int i) {
        super(i);
    }
}
