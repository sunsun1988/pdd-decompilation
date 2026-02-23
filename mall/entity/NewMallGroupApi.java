package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NewMallGroupApi implements Serializable {
    @SerializedName("mall_logo")
    private String mallLogo;
    @SerializedName("mall_name")
    private String mallName;
    @SerializedName("result")
    public JsonElement result;

    public String getMallLogo() {
        return this.mallLogo;
    }

    public String getMallName() {
        return this.mallName;
    }
}
