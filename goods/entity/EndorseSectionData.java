package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EndorseSectionData {
    @SerializedName("lego_data")
    private JsonElement legoData;
    @SerializedName("lego_url")
    private String legoUrl;
    @SerializedName("tags")
    private List<RulerTag> tags;

    public void setTags(List<RulerTag> list) {
        this.tags = list;
    }

    public JsonElement getLegoData() {
        return this.legoData;
    }

    public String getLegoUrl() {
        return this.legoUrl;
    }

    public List<RulerTag> getTags() {
        return this.tags;
    }
}
