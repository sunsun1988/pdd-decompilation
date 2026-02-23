package com.xunmeng.pinduoduo.mall.combiner_order.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static String a(long j, boolean z) {
        String normalReFormatPrice = SourceReFormat.normalReFormatPrice(j, z);
        if (normalReFormatPrice != null) {
            return l.l(normalReFormatPrice);
        }
        return normalReFormatPrice;
    }

    public static String b(String str, boolean z) {
        String normalReFormatPrice = SourceReFormat.normalReFormatPrice(str, z);
        if (normalReFormatPrice != null) {
            return l.l(normalReFormatPrice);
        }
        return normalReFormatPrice;
    }
}
