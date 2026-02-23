package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallDiscountActInfo {
    @SerializedName("activity_desc")
    private String activityDesc;
    @SerializedName("discount_desc")
    private String discountDesc;
    @SerializedName("goods_list")
    private ArrayList<MallHeadActGood> goodList;
    @SerializedName("landing_url")
    private String linkUrl;
    @SerializedName("sub_title_bg_color")
    private String subTitleBgColor;
    @SerializedName("sub_title_color")
    private String subTitleColor;
    @SerializedName("title_color")
    private String titleColor;
    @SerializedName("type")
    private int type;

    public void setActivityDesc(String str) {
        this.activityDesc = str;
    }

    public void setDiscountDesc(String str) {
        this.discountDesc = str;
    }

    public void setGoodList(ArrayList<MallHeadActGood> arrayList) {
        this.goodList = arrayList;
    }

    public void setLinkUrl(String str) {
        this.linkUrl = str;
    }

    public String getActivityDesc() {
        return this.activityDesc;
    }

    public String getDiscountDesc() {
        return this.discountDesc;
    }

    public ArrayList<MallHeadActGood> getGoodList() {
        return this.goodList;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public String getSubTitleBgColor() {
        return this.subTitleBgColor;
    }

    public String getSubTitleColor() {
        return this.subTitleColor;
    }

    public String getTitleColor() {
        return this.titleColor;
    }

    public int getType() {
        return this.type;
    }
}
