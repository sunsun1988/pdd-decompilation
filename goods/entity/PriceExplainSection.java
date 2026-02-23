package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PriceExplainSection {
    @SerializedName("add_content_key")
    private String key;
    @SerializedName("pulldown_title")
    private String pullDownTitle;
    @SerializedName("add_content_value")
    private String value;

    public void setKey(String str) {
        this.key = str;
    }

    public void setPullDownTitle(String str) {
        this.pullDownTitle = str;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public String getKey() {
        return this.key;
    }

    public String getPullDownTitle() {
        return this.pullDownTitle;
    }

    public String getValue() {
        return this.value;
    }
}
