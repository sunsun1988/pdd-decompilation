package com.xunmeng.pinduoduo.deprecated.commonChat.common.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.chat.api.entity.chat.BaseInfo;
import com.xunmeng.pinduoduo.chat.mallsdk.entity.CommonCardText;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommonCardButton;
import com.xunmeng.pinduoduo.deprecated.chat.entity.DoubleColumnItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DynamicCommonCardMessage implements BaseInfo {
    @SerializedName("btn_list")
    private List<CommonCardButton> btnList;
    @SerializedName("card_id")
    private String cardId;
    @SerializedName("goods_info")
    private CardGoodsInfo goodsInfo;
    private String icon;
    @SerializedName("item_list")
    private List<DoubleColumnItem> itemList;
    private CommonCardState state;
    @SerializedName("sub_title")
    private String subTitle;
    @SerializedName("text_list")
    private List<List<CommonCardText>> textList;
    private String title;

    public void setBtnList(List<CommonCardButton> list) {
        this.btnList = list;
    }

    public void setCardId(String str) {
        this.cardId = str;
    }

    public void setItemList(List<DoubleColumnItem> list) {
        this.itemList = list;
    }

    public void setState(CommonCardState commonCardState) {
        this.state = commonCardState;
    }

    public void setTextList(List<List<CommonCardText>> list) {
        this.textList = list;
    }

    public List<CommonCardButton> getBtnList() {
        return this.btnList;
    }

    public String getCardId() {
        return this.cardId;
    }

    public CardGoodsInfo getGoodsInfo() {
        return this.goodsInfo;
    }

    public String getIcon() {
        return this.icon;
    }

    public List<DoubleColumnItem> getItemList() {
        return this.itemList;
    }

    public CommonCardState getState() {
        return this.state;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public List<List<CommonCardText>> getTextList() {
        return this.textList;
    }

    public String getTitle() {
        return this.title;
    }
}
