package com.xunmeng.pinduoduo.goods.entity.section.data;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.goods.entity.PropertyItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    @SerializedName("goods_property")

    /* renamed from: a  reason: collision with root package name */
    public JsonElement f15839a;
    @SerializedName("up_goods_properties")
    private List<PropertyItem> c;

    public List<PropertyItem> b() {
        return this.c;
    }
}
