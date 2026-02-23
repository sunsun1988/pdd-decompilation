package com.xunmeng.pinduoduo.goods.model;

import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class ab {
    public static GoodsUIResponse a(aa aaVar) {
        IntegrationRenderResponse renderResponse;
        GoodsResponse d = aaVar.d();
        if (d == null || (renderResponse = d.getRenderResponse()) == null) {
            return null;
        }
        return renderResponse.getUiResponse();
    }

    public static String b(aa aaVar) {
        GoodsResponse d = aaVar.d();
        if (d == null) {
            return null;
        }
        return d.getGoods_id();
    }

    public static int c(aa aaVar) {
        return -1;
    }

    public static int d(aa aaVar) {
        return -1;
    }

    public static boolean e(aa aaVar) {
        return true;
    }

    public static void f(aa aaVar) {
    }

    public static com.xunmeng.pinduoduo.sku_service.entity.c g(aa aaVar) {
        return null;
    }

    public static String h(aa aaVar) {
        return null;
    }
}
