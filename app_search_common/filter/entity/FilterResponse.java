package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class FilterResponse {
    private String favmall;
    private String flagship;
    @SerializedName("not_show_price")
    private boolean isNotShowPrice;
    private List<SearchFilterPrice> price;
    @SerializedName("promotion_list")
    private List<b> promotionList;
    private List<SearchFilterProperty> property;

    public List<SearchFilterPrice> getPrice() {
        if (this.price == null) {
            this.price = new ArrayList();
        }
        return this.price;
    }

    public List<b> getPromotionList() {
        if (this.promotionList == null) {
            this.promotionList = new ArrayList(2);
        }
        return this.promotionList;
    }

    public List<SearchFilterProperty> getProperty() {
        if (this.property == null) {
            this.property = new ArrayList();
        }
        return this.property;
    }

    public void processElderVersion(FilterResponse filterResponse) {
        if (filterResponse == null) {
            return;
        }
        this.promotionList = filterResponse.getPromotionList();
        setProperty(filterResponse.getProperty());
    }

    public void setNotShowPrice(boolean z) {
        this.isNotShowPrice = z;
    }

    public void setPrice(List<SearchFilterPrice> list) {
        this.price = list;
    }

    public void setProperty(List<SearchFilterProperty> list) {
        this.property = list;
    }

    public String getFavmall() {
        return this.favmall;
    }

    public String getFlagship() {
        return this.flagship;
    }

    public boolean isNotShowPrice() {
        return this.isNotShowPrice;
    }
}
