package com.xunmeng.pinduoduo.sku_checkout.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class FavMallResponse {
    @SerializedName("result")

    /* renamed from: a  reason: collision with root package name */
    public FavResult f21621a;
    @SerializedName(Consts.ERRPR_CODE)
    public int b;
    @SerializedName(Consts.ERROR_MSG)
    public String c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class FavResult {
        @SerializedName("fav_mall")
        private boolean favSuccess;
        @SerializedName("received_coupon")
        private boolean receivedCoupon;

        public boolean isFavSuccess() {
            return this.favSuccess;
        }

        public boolean isReceivedCoupon() {
            return this.receivedCoupon;
        }
    }
}
