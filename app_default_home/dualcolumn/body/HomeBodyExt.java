package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeBodyExt {
    private static final String TAG = "PddHome.HomeBodyExt";
    @SerializedName("coupon_tips")
    private String couponTips;
    @SerializedName("only_show_goods")
    private boolean onlyShowGoods;
    @SerializedName("pass_back_map")
    private Map<String, String> passBackMap;

    public String toString() {
        return "HomeBodyExt{, passBackMap=" + this.passBackMap + ", couponTips='" + this.couponTips + "', onlyShowGoods='" + this.onlyShowGoods + "'}";
    }

    public void setOnlyShowGoods(boolean z) {
        this.onlyShowGoods = z;
    }

    public String getCouponTips() {
        return this.couponTips;
    }

    public Map<String, String> getPassBackMap() {
        return this.passBackMap;
    }

    public boolean isOnlyShowGoods() {
        return this.onlyShowGoods;
    }
}
