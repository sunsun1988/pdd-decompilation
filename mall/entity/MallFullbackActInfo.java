package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallFullbackActInfo {
    @SerializedName("goods")
    private List<MallHeadActGood> goods;
    @SerializedName("link")
    private String link;
    @SerializedName("name")
    private String name;
    @SerializedName("names_list")
    private List<String> nameList;

    public List<String> getNameList() {
        List<String> list = this.nameList;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public void setGoods(List<MallHeadActGood> list) {
        this.goods = list;
    }

    public void setLink(String str) {
        this.link = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public List<MallHeadActGood> getGoods() {
        return this.goods;
    }

    public String getLink() {
        return this.link;
    }

    public String getName() {
        return this.name;
    }
}
