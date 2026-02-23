package com.xunmeng.pinduoduo.checkout_core.data.promotion.platform;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.checkout_core.data.promotion.couponnew.ShopPromotionDetail;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ExtraDisplayMap implements Serializable {
    @SerializedName("is_reach_used_limit")
    private boolean isReachUsedLimit;
    @SerializedName("max_available_num")
    private long maxAvailableNum;
    @SerializedName("promotion_button_desc")
    private ShopPromotionDetail.a promotionButtonDesc;
    @SerializedName("promotion_sub_title")
    private String promotionSubTitle;
    @SerializedName("sp_title")
    private String spTitle;
    @SerializedName("user_possess_num")
    private long userPossessNum;

    public List<DisplayItem> getDisplayItems() {
        ShopPromotionDetail.a aVar = this.promotionButtonDesc;
        if (aVar == null) {
            return null;
        }
        return aVar.a();
    }

    public void setMaxAvailableNum(long j) {
        this.maxAvailableNum = j;
    }

    public void setReachUsedLimit(boolean z) {
        this.isReachUsedLimit = z;
    }

    public void setSpTitle(String str) {
        this.spTitle = str;
    }

    public void setUserPossessNum(long j) {
        this.userPossessNum = j;
    }

    public long getMaxAvailableNum() {
        return this.maxAvailableNum;
    }

    public ShopPromotionDetail.a getPromotionButtonDesc() {
        return this.promotionButtonDesc;
    }

    public String getPromotionSubTitle() {
        return this.promotionSubTitle;
    }

    public String getSpTitle() {
        return this.spTitle;
    }

    public long getUserPossessNum() {
        return this.userPossessNum;
    }

    public boolean isReachUsedLimit() {
        return this.isReachUsedLimit;
    }
}
