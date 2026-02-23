package com.xunmeng.pinduoduo.goods.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.BottomBuyingSection;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.navigation.BottomMultiGroup;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public final class k {
    public static boolean a(GoodsEntity goodsEntity) {
        GoodsEntity.GoodsActivity goodsActivity;
        return (goodsEntity == null || (goodsActivity = goodsEntity.getGoodsActivity()) == null || goodsActivity.getActivity_start_time() < com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000) ? false : true;
    }

    public static boolean e(GoodsEntity goodsEntity, int i) {
        GoodsEntity.GoodsActivity goodsActivity;
        return (goodsEntity == null || (goodsActivity = goodsEntity.getGoodsActivity()) == null || goodsActivity.getActivity_type() != i) ? false : true;
    }

    private static int g(GoodsResponse goodsResponse) {
        GoodsEntity.GoodsActivity goodsActivity;
        if (goodsResponse == null || (goodsActivity = goodsResponse.getGoodsActivity()) == null) {
            return -1;
        }
        return goodsActivity.getActivity_type();
    }

    public static boolean f(com.xunmeng.pinduoduo.goods.model.aa aaVar, int i) {
        if (aaVar != null && g(aaVar.d()) == i) {
            return true;
        }
        return false;
    }

    public static boolean b(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        BottomBuyingSection e = ab.e(aaVar);
        if (e != null && TextUtils.equals(e.getType(), "user_limit")) {
            return true;
        }
        return false;
    }

    public static boolean c(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        BottomBuyingSection e = ab.e(aaVar);
        if (e != null && TextUtils.equals(e.getType(), "exactly_quantity_sale")) {
            return true;
        }
        return false;
    }

    public static String d(com.xunmeng.pinduoduo.goods.model.aa aaVar) {
        BottomMultiGroup bottomMultiGroup;
        BottomBuyingSection e = ab.e(aaVar);
        if (e == null || (bottomMultiGroup = e.getBottomMultiGroup()) == null) {
            return com.pushsdk.a.d;
        }
        return bottomMultiGroup.getDesc();
    }
}
