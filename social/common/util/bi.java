package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bi {
    private static Boolean c;

    public static boolean a() {
        if (c == null) {
            c = Boolean.valueOf(ci.bi());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(c);
    }

    public static String b(com.xunmeng.pinduoduo.social.common.g.d dVar, Moment.Goods goods) {
        boolean C;
        if (dVar != null) {
            C = dVar.u();
        } else {
            C = y.C();
        }
        if (C && goods != null && goods.isSoldOut() && !TextUtils.isEmpty(goods.getGoodsSoldOutPageLinkUrl())) {
            return goods.getGoodsSoldOutPageLinkUrl();
        }
        return null;
    }
}
