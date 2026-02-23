package com.xunmeng.pinduoduo.image_search.entity.box;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageCategory {
    @SerializedName("image_cate1_id")
    private long imageCate1Id;
    @SerializedName("image_cate1_name")
    private String imageCate1Name;
    @SerializedName("image_cate2_id")
    private long imageCate2Id;
    @SerializedName("image_cate2_name")
    private String imageCate2Name;

    public boolean isInvalid() {
        if (this.imageCate1Id == 0 && this.imageCate2Id == 0) {
            return true;
        }
        return false;
    }

    public void setImageCate1Id(long j) {
        this.imageCate1Id = j;
    }

    public void setImageCate2Id(long j) {
        this.imageCate2Id = j;
    }

    public long getImageCate1Id() {
        return this.imageCate1Id;
    }

    public String getImageCate1Name() {
        return this.imageCate1Name;
    }

    public long getImageCate2Id() {
        return this.imageCate2Id;
    }

    public String getImageCate2Name() {
        return this.imageCate2Name;
    }
}
