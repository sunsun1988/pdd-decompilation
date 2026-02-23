package com.xunmeng.pinduoduo.goods.promotions;

import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public enum PromotionsYellowLabel {
    NEW_CUSTOMERS_COUPON("new_customers_coupon", 6, R.string.app_goods_common_new_customer),
    LIMITED_FREE_ORDER("limited_free_order", 3, R.string.app_goods_common_free_order),
    MULTI_GOODS("multi_goods_event", 5, R.string.app_goods_common_multi_goods),
    PROMOTION_PRICE_ACTIVITY("promotion_price_activity", 8, 0),
    LIMITED_DISCOUNT("promotion_price_activity_time", 1, R.string.app_goods_common_limit_time),
    LIMITED_SALES_DISCOUNT("promotion_price_activity_count", 2, R.string.app_goods_common_limit_count),
    NEW_USER_ONLY("new_user_only", 22, R.string.app_goods_common_new_user_only);
    
    private int descId;
    private String name;
    private int type;

    public String getDesc() {
        return ImString.get(this.descId);
    }

    PromotionsYellowLabel(String str, int i, int i2) {
        this.name = str;
        this.type = i;
        this.descId = i2;
    }

    public String getName() {
        return this.name;
    }

    public int getType() {
        return this.type;
    }
}
