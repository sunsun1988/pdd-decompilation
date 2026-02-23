package com.xunmeng.pinduoduo.social.topic.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicTopModuleType {
    @SerializedName("top_module_type")
    private int topModuleType;

    public String toString() {
        return "TopicTopModuleType{topModuleType=" + this.topModuleType + '}';
    }

    public void setTopModuleType(int i) {
        this.topModuleType = i;
    }

    public int getTopModuleType() {
        return this.topModuleType;
    }
}
