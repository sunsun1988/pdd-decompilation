package com.xunmeng.pinduoduo.goods.bottom.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(String str, String str2) {
        Logger.logE(str, str2, "0");
        if (j.o()) {
            com.xunmeng.pinduoduo.goods.m.a.c.a(63001, "bottom_section_error", str2);
        }
    }

    public static boolean b(ProductDetailFragment productDetailFragment) {
        m z = productDetailFragment.z();
        if (z != null && z.R) {
            return true;
        }
        return false;
    }
}
