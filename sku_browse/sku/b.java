package com.xunmeng.pinduoduo.sku_browse.sku;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sku_browse.sku.SkuTitle;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static SkuTitle.b a(List<SkuTitle.b> list, int i) {
        return (SkuTitle.b) l.y(list, (i >= l.u(list) || i < 0) ? 0 : 0);
    }
}
