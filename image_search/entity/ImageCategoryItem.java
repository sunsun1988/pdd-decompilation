package com.xunmeng.pinduoduo.image_search.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageCategoryItem {
    @SerializedName("image_cate1_id")
    private long imageCate1Id;
    @SerializedName("image_cate2_id")
    private long imageCate2Id;
    @SerializedName("show_name")
    private String showName;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageCategoryItem)) {
            return false;
        }
        String str = this.showName;
        String str2 = ((ImageCategoryItem) obj).showName;
        if (str != null) {
            return l.R(str, str2);
        }
        return str2 == null;
    }

    public int hashCode() {
        String str = this.showName;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public long getImageCate1Id() {
        return this.imageCate1Id;
    }

    public long getImageCate2Id() {
        return this.imageCate2Id;
    }

    public String getShowName() {
        return this.showName;
    }
}
