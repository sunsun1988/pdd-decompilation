package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RecGoodsResponse {
    @SerializedName("exposure_ext_idx")
    private int exposureIdx;
    @SerializedName("flip")
    private String flip;
    @SerializedName("goods_list")
    private List<i> goodsList;
    @SerializedName("opt_title")
    private String optTitle;
    @SerializedName("search_ext")
    private a searchExtEntity;

    public List<i> getGoodsList() {
        List<i> list = this.goodsList;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public int getPrefetchGoodsScene() {
        a aVar = this.searchExtEntity;
        if (aVar != null) {
            return aVar.a();
        }
        return 0;
    }

    public int getExposureIdx() {
        return this.exposureIdx;
    }

    public String getFlip() {
        return this.flip;
    }

    public String getOptTitle() {
        return this.optTitle;
    }
}
