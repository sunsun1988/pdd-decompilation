package com.xunmeng.pinduoduo.classification.entity;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ThreeLevelClassification extends BaseChildData {
    @SerializedName("image_url")
    private String imageUrl;
    private transient int mChildIdx;

    public String getImageUrl() {
        String str = this.imageUrl;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public void setChildIdx(int i) {
        this.mChildIdx = i;
    }

    public int getChildIdx() {
        return this.mChildIdx;
    }
}
