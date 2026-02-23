package com.xunmeng.pinduoduo.checkout_core.data;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.SkuIcon;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    @SerializedName("sku_id")

    /* renamed from: a  reason: collision with root package name */
    public String f13187a;
    @SerializedName("thumb_url")
    public String b;
    @SerializedName("watermark_suffix")
    public String c;
    @SerializedName("quantity")
    public long d;
    @SerializedName("normal_price")
    public long e;
    @SerializedName("group_price")
    public long f;
    @SerializedName("weight")
    public long g;
    @SerializedName("ware_id")
    public String h;
    @SerializedName("sku_pre_sale_icon")
    public SkuIcon i;
    @SerializedName("spec")
    private List<Object> j;
    @SerializedName("specifications")
    private List<String> k;
}
