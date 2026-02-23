package com.xunmeng.pinduoduo.home.base.coupon.price;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CouponPriceInfo {
    private static final long NOT_SAFE_CODE = 40002;
    @SerializedName(Consts.ERRPR_CODE)
    private long errorCode;
    @SerializedName("goods_price_map")
    private Map<String, PriceInfo> goodsPriceMap;
    @SerializedName("success")
    private boolean success;

    public boolean isNotSafe() {
        if (this.errorCode == NOT_SAFE_CODE) {
            return true;
        }
        return false;
    }

    public void setErrorCode(long j) {
        this.errorCode = j;
    }

    public void setGoodsPriceMap(Map<String, PriceInfo> map) {
        this.goodsPriceMap = map;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public Map<String, PriceInfo> getGoodsPriceMap() {
        return this.goodsPriceMap;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
