package com.xunmeng.pinduoduo.sku_checkout.checkout.components.g;

import android.app.Activity;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.LiteContractHelper;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.g;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends LiteContractHelper {
    public static void e(int i, com.xunmeng.pinduoduo.sku_checkout.g.a aVar, String str, com.xunmeng.pinduoduo.checkout_core.promotion.litecontract.a aVar2, Object obj, Activity activity, boolean z, LiteContractHelper.a aVar3) {
        String str2;
        long L;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.b.a aVar4 = aVar.aZ().p;
        String str3 = com.pushsdk.a.d;
        if (aVar4 != null) {
            str2 = aVar4.n;
        } else {
            str2 = com.pushsdk.a.d;
        }
        String str4 = (String) f.c(aVar.aZ()).h(b.f21294a).h(c.f21295a).h(d.f21296a).h(e.f21297a).j(com.pushsdk.a.d);
        if (l.R("WEIXIN_CREDIT", str4)) {
            L = com.xunmeng.pinduoduo.sku_checkout.checkout.c.a.b(aVar.aZ().m);
        } else {
            L = g.L(aVar.aZ());
        }
        long j = L;
        if (aVar.bJ() != null) {
            str3 = aVar.bJ().getSku_id();
        }
        a(i, str3, aVar.aq(), str2, j, str4, str, aVar2, obj, activity, z, aVar3);
    }
}
