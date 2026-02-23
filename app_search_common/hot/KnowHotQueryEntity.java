package com.xunmeng.pinduoduo.app_search_common.hot;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class KnowHotQueryEntity extends HotQueryEntity {
    @SerializedName("prec")
    private JsonElement prec;

    public JsonElement getPrec() {
        return this.prec;
    }
}
