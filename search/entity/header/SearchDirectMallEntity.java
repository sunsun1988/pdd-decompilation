package com.xunmeng.pinduoduo.search.entity.header;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.g;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchDirectMallEntity implements com.xunmeng.pinduoduo.search.common_mall.a {
    @SerializedName("display_items_1")
    private List<g> displayItemsFirst;
    @SerializedName("display_items_2")
    private List<g> displayItemsSecond;
    @SerializedName("mall_logo")
    private String logo;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("mall_type")
    private String mallType;
    @SerializedName("pdd_route")
    private String pddRoute;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchDirectMallEntity searchDirectMallEntity = (SearchDirectMallEntity) obj;
        return q.a(this.mallId, searchDirectMallEntity.mallId) && q.a(this.logo, searchDirectMallEntity.logo) && q.a(this.pddRoute, searchDirectMallEntity.pddRoute) && q.a(this.mallType, searchDirectMallEntity.mallType) && q.a(this.displayItemsFirst, searchDirectMallEntity.displayItemsFirst) && q.a(this.displayItemsSecond, searchDirectMallEntity.displayItemsSecond);
    }

    public int hashCode() {
        return q.c(this.mallId, this.logo, this.pddRoute, this.mallType, this.displayItemsFirst, this.displayItemsSecond);
    }

    public boolean isTalentStationType() {
        return l.R("2", this.mallType);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public String getAnchorId() {
        return com.xunmeng.pinduoduo.search.common_mall.b.b(this);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public int getLiveStatus() {
        return com.xunmeng.pinduoduo.search.common_mall.b.c(this);
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public String getRoomId() {
        return com.xunmeng.pinduoduo.search.common_mall.b.a(this);
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public List<g> getDisplayItemsFirstLine() {
        return this.displayItemsFirst;
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public List<g> getDisplayItemsSecondLine() {
        return this.displayItemsSecond;
    }

    public String getLogo() {
        return this.logo;
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public String getMallId() {
        return this.mallId;
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public String getMallType() {
        return this.mallType;
    }

    @Override // com.xunmeng.pinduoduo.search.common_mall.a
    public String getPddRoute() {
        return this.pddRoute;
    }
}
