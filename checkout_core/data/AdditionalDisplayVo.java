package com.xunmeng.pinduoduo.checkout_core.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.checkout_core.data.additionalService.AdditionalSrvItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AdditionalDisplayVo {
    public static com.android.efix.a efixTag;
    @SerializedName("additional_srv_items")
    private List<AdditionalSrvItem> additionalSrvItems;

    public void setAdditionalSrvItems(List<AdditionalSrvItem> list) {
        this.additionalSrvItems = list;
    }

    public List<AdditionalSrvItem> getAdditionalSrvItems() {
        return this.additionalSrvItems;
    }
}
