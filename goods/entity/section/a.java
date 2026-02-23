package com.xunmeng.pinduoduo.goods.entity.section;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.goods.entity.GoodsDynamicSection;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallOnlineStatus;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends GoodsMallOnlineStatus {
    @SerializedName("require_extra_transmission")

    /* renamed from: a  reason: collision with root package name */
    public JsonElement f15830a;
    @SerializedName("section_list")
    private List<GoodsDynamicSection> d;
    @SerializedName("carousel_section_list")
    private List<com.xunmeng.pinduoduo.goods.entity.section.b.a> e;

    public List<GoodsDynamicSection> b() {
        return this.d;
    }

    public List<com.xunmeng.pinduoduo.goods.entity.section.b.a> c() {
        return this.e;
    }
}
