package com.xunmeng.pinduoduo.mall.recommend;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallRecommendGoods extends com.xunmeng.pinduoduo.mall.i.a {
    @SerializedName("goods_icon_list")
    public List<IconTag> goodsIconList;
    private transient boolean isKeepPlace;
    private transient boolean isLeft;

    public void setKeepPlace(boolean z) {
        this.isKeepPlace = z;
    }

    public void setLeft(boolean z) {
        this.isLeft = z;
    }

    public List<IconTag> getGoodsIconList() {
        return this.goodsIconList;
    }

    public boolean isLeft() {
        return this.isLeft;
    }
}
