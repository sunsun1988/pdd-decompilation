package com.xunmeng.pinduoduo.checkout_core.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    @SerializedName("multi_choose_labels")
    private List<DisplayItem> d;
    @SerializedName("click_multi_choose_labels")
    private List<DisplayItem> e;
    @SerializedName("header_tag")
    private List<a> f;

    public List<DisplayItem> a() {
        return this.d;
    }

    public List<DisplayItem> b() {
        return this.e;
    }

    public List<a> c() {
        return this.f;
    }
}
