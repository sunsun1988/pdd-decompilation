package com.xunmeng.pinduoduo.app_favorite_mall.entity.tabs;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BestGoodsResponse {
    @SerializedName(Consts.ERRPR_CODE)
    private int errorCode;
    @SerializedName("result")
    private BestGoodsResult result;
    @SerializedName("success")
    private boolean success;

    public void setErrorCode(int i) {
        this.errorCode = i;
    }

    public void setResult(BestGoodsResult bestGoodsResult) {
        this.result = bestGoodsResult;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public BestGoodsResult getResult() {
        return this.result;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
