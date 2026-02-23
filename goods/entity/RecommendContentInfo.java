package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RecommendContentInfo {
    @SerializedName("data_list")
    private RecommendContentInfoDataList dataList;

    public void setDataList(RecommendContentInfoDataList recommendContentInfoDataList) {
        this.dataList = recommendContentInfoDataList;
    }

    public RecommendContentInfoDataList getDataList() {
        return this.dataList;
    }
}
