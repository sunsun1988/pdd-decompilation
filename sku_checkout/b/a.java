package com.xunmeng.pinduoduo.sku_checkout.b;

import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b() {
        return e() + "/api/promotion/batch_auto_take_merchant_coupon";
    }

    public static String c() {
        return e() + "/api/promotion/batch_take_merchant_coupon_for_cell";
    }

    public static String d() {
        return e() + "/api/promotion/batch_take_merchant_coupon_for_order";
    }

    public static HashMap<String, String> a() {
        return c.b();
    }

    private static String e() {
        return b.a(NewBaseApplication.getContext());
    }
}
