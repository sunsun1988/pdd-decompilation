package com.xunmeng.pinduoduo.timeline.moment_feed.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.social.common.entity.CommonGoodsEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SoldOutRecGoodsListResponse {
    @SerializedName("goods_list")
    private List<CommonGoodsEntity> commonGoodsEntityList;
    @SerializedName("has_more")
    private boolean hasMore;

    public String toString() {
        return "SoldOutRecGoodsListResponse{hasMore=" + this.hasMore + ",commonGoodsEntityList=" + this.commonGoodsEntityList + '}';
    }

    public void setCommonGoodsEntityList(List<CommonGoodsEntity> list) {
        this.commonGoodsEntityList = list;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public List<CommonGoodsEntity> getCommonGoodsEntityList() {
        return this.commonGoodsEntityList;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
