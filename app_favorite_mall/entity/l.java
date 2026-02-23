package com.xunmeng.pinduoduo.app_favorite_mall.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.FavoriteMallInfo;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    @SerializedName("price")
    private long d;
    @SerializedName("link_url")
    private String e;
    @SerializedName("desc")
    private String f;
    @SerializedName("goods_list")
    private List<FavoriteMallInfo.Goods> g;
    @SerializedName("price_section")
    private s h;
    @SerializedName("pic")
    private IconTag i;

    public List<FavoriteMallInfo.Goods> c() {
        List<FavoriteMallInfo.Goods> list = this.g;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public IconTag a() {
        return this.i;
    }

    public s b() {
        return this.h;
    }
}
