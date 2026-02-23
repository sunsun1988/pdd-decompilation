package com.xunmeng.pinduoduo.goods.util;

import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.RecommendGoodsListFinal;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aa {
    public static List<RecommendGoodsListFinal.GoodsData> c(RecommendGoodsListFinal recommendGoodsListFinal) {
        RecommendGoodsListFinal.RecommendData data;
        if (recommendGoodsListFinal == null || (data = recommendGoodsListFinal.getData()) == null) {
            return null;
        }
        return data.getGoodsList();
    }

    public static boolean b(com.xunmeng.pinduoduo.goods.model.m mVar) {
        if (mVar != null && a(mVar) && mVar.ai()) {
            return true;
        }
        return false;
    }

    public static boolean a(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        GoodsResponse a2 = ab.a(aaVar);
        if (a2 == null || a2.getShowRec() != 1) {
            return false;
        }
        return true;
    }
}
