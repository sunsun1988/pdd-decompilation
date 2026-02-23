package com.xunmeng.pinduoduo.search.i;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static String a(HotQueryEntity hotQueryEntity) {
        if (!hotQueryEntity.getTagItemList().isEmpty() && l.y(hotQueryEntity.getTagItemList(), 0) != null) {
            return ((HotQueryEntity.TagItem) l.y(hotQueryEntity.getTagItemList(), 0)).getType();
        }
        return "q";
    }
}
