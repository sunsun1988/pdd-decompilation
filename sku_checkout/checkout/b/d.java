package com.xunmeng.pinduoduo.sku_checkout.checkout.b;

import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b a(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.a.a aVar2;
        if (aVar == null || (aVar2 = aVar.p) == null) {
            return null;
        }
        return new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b(aVar2);
    }

    public static boolean d(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.b bVar2;
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.e eVar;
        if (bVar == null || (bVar2 = bVar.x) == null || (eVar = bVar2.f21267a) == null || eVar.h) {
            return false;
        }
        return TextUtils.isEmpty(eVar.f21270a) || TextUtils.isEmpty(eVar.b);
    }

    public static boolean e(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g gVar;
        return (bVar == null || (gVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g) com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(f.f21164a).j(null)) == null || !TextUtils.isEmpty(gVar.c)) ? false : true;
    }

    public static com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g b(com.xunmeng.pinduoduo.sku_checkout.checkout.data.d.a aVar) {
        com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.l lVar = (com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.l) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar).h(e.f21163a).j(null);
        if (lVar == null) {
            return null;
        }
        com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g gVar = new com.xunmeng.pinduoduo.sku_checkout.checkout.components.c.g();
        gVar.b = lVar.e;
        gVar.c = lVar.f;
        gVar.f21272a = lVar.d;
        return gVar;
    }

    public static boolean c(com.xunmeng.pinduoduo.sku_checkout.checkout.components.b bVar) {
        if (!d(bVar) && !e(bVar)) {
            return false;
        }
        return true;
    }
}
