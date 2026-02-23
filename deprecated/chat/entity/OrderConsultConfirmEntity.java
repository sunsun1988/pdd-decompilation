package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class OrderConsultConfirmEntity implements BaseInfo {
    @SerializedName("btns")
    private List<CommonCardButton> btnList;
    @SerializedName("goods_info")
    private CommonCardGoods goodsInfo;
    @SerializedName("mall_id")
    private String mallId;
    private String title;

    public List<CommonCardButton> getBtnList() {
        return this.btnList;
    }

    public CommonCardGoods getGoodsInfo() {
        return this.goodsInfo;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getTitle() {
        return this.title;
    }
}
