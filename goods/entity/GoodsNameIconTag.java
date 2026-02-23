package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.IconTag;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsNameIconTag extends IconTag {
    @SerializedName("click_url")
    private String clickUrl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GoodsNameIconTag)) {
            return false;
        }
        GoodsNameIconTag goodsNameIconTag = (GoodsNameIconTag) obj;
        if (goodsNameIconTag.getId() != getId()) {
            return false;
        }
        if (getUrl() != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(getUrl(), goodsNameIconTag.getUrl());
        }
        return goodsNameIconTag.getUrl() == null;
    }

    public int hashCode() {
        int i;
        if (getUrl() != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(getUrl());
        } else {
            i = 0;
        }
        return (i * 31) + ((int) (getId() ^ (getId() >>> 32)));
    }

    public String getClickUrl() {
        return this.clickUrl;
    }
}
