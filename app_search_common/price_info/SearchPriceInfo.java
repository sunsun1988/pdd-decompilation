package com.xunmeng.pinduoduo.app_search_common.price_info;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchPriceInfo {
    private static final long NOT_SAFE_CODE = 40002;
    @SerializedName(Consts.ERRPR_CODE)
    private long errorCode;
    @SerializedName("goods_price_map")
    private Map<String, PriceInfo> priceInfoMap;
    @SerializedName("success")
    private boolean success;

    public Map<String, PriceInfo> getPriceInfoMap() {
        if (this.priceInfoMap == null) {
            this.priceInfoMap = new HashMap();
        }
        return this.priceInfoMap;
    }

    public boolean isNotSafe() {
        if (this.errorCode == NOT_SAFE_CODE) {
            return true;
        }
        return false;
    }

    public void setErrorCode(long j) {
        this.errorCode = j;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public long getErrorCode() {
        return this.errorCode;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
