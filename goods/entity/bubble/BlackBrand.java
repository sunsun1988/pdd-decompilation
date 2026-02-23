package com.xunmeng.pinduoduo.goods.entity.bubble;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BlackBrand implements Serializable {
    @SerializedName("brand")
    private String brand;
    @SerializedName("desc")
    private String desc;
    @SerializedName("logo")
    private String logo;

    public String getBrand() {
        return this.brand;
    }

    public String getDesc() {
        return this.desc;
    }

    public String getLogo() {
        return this.logo;
    }
}
