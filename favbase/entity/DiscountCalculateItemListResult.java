package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DiscountCalculateItemListResult {
    @SerializedName(Consts.ERRPR_CODE)
    private int errorCode;
    @SerializedName("result")
    private a result;
    @SerializedName("success")
    private boolean success;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {
        @SerializedName("discount_calculate_item_list")

        /* renamed from: a  reason: collision with root package name */
        public List<i> f15047a;
    }

    public List<i> getDiscountCalculateItemList() {
        a aVar = this.result;
        if (aVar == null) {
            return Collections.emptyList();
        }
        List<i> list = aVar.f15047a;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
